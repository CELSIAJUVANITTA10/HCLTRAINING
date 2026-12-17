
package com.hcl.provider.service;

import com.hcl.provider.dto.ProviderAvailabilityRequest;
import com.hcl.provider.dto.ProviderRequest;
import com.hcl.provider.dto.ProviderResponse;
import com.hcl.provider.entity.Provider;
import com.hcl.provider.entity.ProviderStatus;
import com.hcl.provider.exception.DuplicateResourceException;
import com.hcl.provider.exception.ResourceNotFoundException;
import com.hcl.provider.repository.ProviderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProviderService {

    private final ProviderRepository providerRepository;

    public ProviderService(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    // Create Provider
    public ProviderResponse createProvider(ProviderRequest request) {

        if (providerRepository.existsByUserId(request.getUserId())) {
            throw new DuplicateResourceException(
                    "Provider profile already exists for this user"
            );
        }

        if (providerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email is already registered"
            );
        }

        if (providerRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException(
                    "Phone number is already registered"
            );
        }

        Provider provider = new Provider();

        provider.setUserId(request.getUserId());
        provider.setFullName(request.getFullName());
        provider.setPhone(request.getPhone());
        provider.setEmail(request.getEmail());
        provider.setExperienceYears(request.getExperienceYears());
        provider.setServicePincodes(request.getServicePincodes());

        Provider savedProvider = providerRepository.save(provider);

        return convertToResponse(savedProvider);
    }

    // Get All Providers
    @Transactional(readOnly = true)
    public List<ProviderResponse> getAllProviders() {

        return providerRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Provider By ID
    @Transactional(readOnly = true)
    public ProviderResponse getProviderById(Long id) {

        Provider provider = getProviderEntity(id);

        return convertToResponse(provider);
    }

    // Update Provider
    public ProviderResponse updateProvider(
            Long id,
            ProviderRequest request) {

        Provider provider = getProviderEntity(id);

        providerRepository.findByEmail(request.getEmail())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Email is already registered"
                    );
                });

        providerRepository.findByPhone(request.getPhone())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Phone number is already registered"
                    );
                });

        provider.setFullName(request.getFullName());
        provider.setPhone(request.getPhone());
        provider.setEmail(request.getEmail());
        provider.setExperienceYears(request.getExperienceYears());
        provider.setServicePincodes(request.getServicePincodes());

        Provider updatedProvider = providerRepository.save(provider);

        return convertToResponse(updatedProvider);
    }

    // Update Provider Availability
    public ProviderResponse updateAvailability(
            Long id,
            ProviderAvailabilityRequest request) {

        Provider provider = getProviderEntity(id);

        if (Boolean.TRUE.equals(request.getAvailable())) {

            if (!provider.isVerified()) {
                throw new IllegalArgumentException(
                        "Provider must be verified before becoming available"
                );
            }

            if (provider.getStatus() != ProviderStatus.ACTIVE) {
                throw new IllegalArgumentException(
                        "Inactive or suspended providers cannot become available"
                );
            }
        }

        provider.setAvailable(request.getAvailable());

        Provider updatedProvider = providerRepository.save(provider);

        return convertToResponse(updatedProvider);
    }

    // Verify Provider
    public ProviderResponse verifyProvider(Long id) {

        Provider provider = getProviderEntity(id);

        if (provider.getStatus() == ProviderStatus.SUSPENDED) {
            throw new IllegalArgumentException(
                    "Suspended providers cannot be verified"
            );
        }

        provider.setVerified(true);

        Provider verifiedProvider = providerRepository.save(provider);

        return convertToResponse(verifiedProvider);
    }

    // Update Provider Status
    public ProviderResponse updateStatus(Long id, ProviderStatus status) {

        Provider provider = getProviderEntity(id);

        if (provider.getStatus() == ProviderStatus.SUSPENDED
                && status == ProviderStatus.ACTIVE) {

            throw new IllegalArgumentException(
                    "Suspended provider cannot be activated directly"
            );
        }

        provider.setStatus(status);

        if (status != ProviderStatus.ACTIVE) {
            provider.setAvailable(false);
        }

        Provider updatedProvider = providerRepository.save(provider);

        return convertToResponse(updatedProvider);
    }

    // Find Provider Entity
    private Provider getProviderEntity(Long id) {

        return providerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Provider not found with ID: " + id
                        )
                );
    }

    // Convert Entity to Response DTO
    private ProviderResponse convertToResponse(Provider provider) {

        ProviderResponse response = new ProviderResponse();

        response.setId(provider.getId());
        response.setUserId(provider.getUserId());
        response.setFullName(provider.getFullName());
        response.setPhone(provider.getPhone());
        response.setEmail(provider.getEmail());
        response.setExperienceYears(provider.getExperienceYears());
        response.setServicePincodes(provider.getServicePincodes());
        response.setVerified(provider.isVerified());
        response.setAvailable(provider.isAvailable());
        response.setStatus(provider.getStatus());
        response.setCreatedAt(provider.getCreatedAt());
        response.setUpdatedAt(provider.getUpdatedAt());

        return response;
    }
}
