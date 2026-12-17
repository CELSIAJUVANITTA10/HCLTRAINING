package com.hcl.provider.dto;

import com.hcl.provider.entity.ProviderStatus;
import jakarta.validation.constraints.NotNull;

public class ProviderStatusRequest {

    @NotNull(message = "Provider status is required")
    private ProviderStatus status;

    public ProviderStatus getStatus() {
        return status;
    }

    public void setStatus(ProviderStatus status) {
        this.status = status;
    }
}