
package com.hcl.catalog.controller;

import com.hcl.catalog.dto.ServiceRequest;
import com.hcl.catalog.dto.ServiceResponse;
import com.hcl.catalog.service.ServiceService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServiceController {

    private final ServiceService serviceService;

    public ServiceController(ServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @PostMapping
    public ResponseEntity<ServiceResponse> createService(
            @Valid @RequestBody ServiceRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(serviceService.createService(request));
    }

    @GetMapping
    public ResponseEntity<List<ServiceResponse>> getAllServices() {

        return ResponseEntity.ok(serviceService.getAllServices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceResponse> getServiceById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(serviceService.getServiceById(id));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ServiceResponse>> getServicesByCategory(
            @PathVariable Long categoryId
    ) {
        return ResponseEntity.ok(
                serviceService.getServicesByCategory(categoryId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceResponse> updateService(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRequest request
    ) {
        return ResponseEntity.ok(
                serviceService.updateService(id, request)
        );
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateService(
            @PathVariable Long id
    ) {
        serviceService.deactivateService(id);
        return ResponseEntity.noContent().build();
    }

    // Activate an inactive service
    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activateService(
            @PathVariable Long id
    ) {
        serviceService.activateService(id);
        return ResponseEntity.noContent().build();
    }
}
