
package com.hcl.provider.dto;

import jakarta.validation.constraints.NotNull;

public class ProviderAvailabilityRequest {

    @NotNull(message = "Availability status is required")
    private Boolean available;

    public ProviderAvailabilityRequest() {
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }
}
