
package com.hcl.provider.controller;

import com.hcl.provider.dto.ProviderAvailabilityRequest;
import com.hcl.provider.dto.ProviderRequest;
import com.hcl.provider.dto.ProviderResponse;
import com.hcl.provider.dto.ProviderStatusRequest;
import com.hcl.provider.service.ProviderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/providers")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    // Create Provider
    @PostMapping
    public ResponseEntity<ProviderResponse> createProvider(
            @Valid @RequestBody ProviderRequest request) {

        ProviderResponse response = providerService.createProvider(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Providers
    @GetMapping
    public ResponseEntity<List<ProviderResponse>> getAllProviders() {

        return ResponseEntity.ok(providerService.getAllProviders());
    }

    // Get Provider By ID
    @GetMapping("/{id}")
    public ResponseEntity<ProviderResponse> getProviderById(
            @PathVariable Long id) {

        return ResponseEntity.ok(providerService.getProviderById(id));
    }

    // Update Provider
    @PutMapping("/{id}")
    public ResponseEntity<ProviderResponse> updateProvider(
            @PathVariable Long id,
            @Valid @RequestBody ProviderRequest request) {

        return ResponseEntity.ok(
                providerService.updateProvider(id, request)
        );
    }

    // Update Availability
    @PatchMapping("/{id}/availability")
    public ResponseEntity<ProviderResponse> updateAvailability(
            @PathVariable Long id,
            @Valid @RequestBody ProviderAvailabilityRequest request) {

        return ResponseEntity.ok(
                providerService.updateAvailability(id, request)
        );
    }

    // Verify Provider
    @PatchMapping("/{id}/verify")
    public ResponseEntity<ProviderResponse> verifyProvider(
            @PathVariable Long id) {

        return ResponseEntity.ok(providerService.verifyProvider(id));
    }

    // Update Provider Status
    @PatchMapping("/{id}/status")
    public ResponseEntity<ProviderResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody ProviderStatusRequest request) {

        return ResponseEntity.ok(
                providerService.updateStatus(id, request.getStatus())
        );
    }
}
