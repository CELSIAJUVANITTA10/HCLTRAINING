package com.hcl.booking.client;

import com.hcl.booking.exception.ExternalServiceException;
import com.hcl.booking.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@Component
public class CatalogServiceClient {

    private final RestClient restClient;

    public CatalogServiceClient(
            RestClient.Builder builder,
            @Value("${catalog.service.base-url}") String baseUrl) {

        this.restClient = builder
                .baseUrl(baseUrl)
                .build();
    }

    public CatalogServiceResponse getServiceById(Long serviceId) {

        try {
            return restClient.get()
                    .uri("/api/services/{id}", serviceId)
                    .retrieve()
                    .onStatus(
                            HttpStatusCode::is4xxClientError,
                            (request, response) -> {
                                if (response.getStatusCode().value() == 404) {
                                    throw new ResourceNotFoundException(
                                            "Service not found in Catalog Service"
                                    );
                                }

                                throw new ExternalServiceException(
                                        "Catalog Service rejected the request"
                                );
                            }
                    )
                    .onStatus(
                            HttpStatusCode::is5xxServerError,
                            (request, response) -> {
                                throw new ExternalServiceException(
                                        "Catalog Service is currently unavailable"
                                );
                            }
                    )
                    .body(CatalogServiceResponse.class);

        } catch (ResourceNotFoundException ex) {
            throw ex;
        } catch (ExternalServiceException ex) {
            throw ex;
        } catch (RestClientException ex) {
            throw new ExternalServiceException(
                    "Unable to communicate with Catalog Service"
            );
        }
    }
}
