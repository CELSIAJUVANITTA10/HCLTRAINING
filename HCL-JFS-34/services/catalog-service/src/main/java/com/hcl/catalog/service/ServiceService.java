package com.hcl.catalog.service;

import com.hcl.catalog.dto.ServiceRequest;
import com.hcl.catalog.dto.ServiceResponse;
import com.hcl.catalog.entity.Category;
import com.hcl.catalog.entity.Service;
import com.hcl.catalog.enums.ServiceStatus;
import com.hcl.catalog.exception.DuplicateResourceException;
import com.hcl.catalog.exception.ResourceNotFoundException;
import com.hcl.catalog.repository.CategoryRepository;
import com.hcl.catalog.repository.ServiceRepository;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component("catalogServiceManager")
@Transactional
public class ServiceService {

    private final ServiceRepository serviceRepository;
    private final CategoryRepository categoryRepository;

    public ServiceService(
            ServiceRepository serviceRepository,
            CategoryRepository categoryRepository
    ) {
        this.serviceRepository = serviceRepository;
        this.categoryRepository = categoryRepository;
    }

    public ServiceResponse createService(ServiceRequest request) {

        if (serviceRepository.existsByNameIgnoreCase(request.getName())) {
            throw new DuplicateResourceException(
                    "Service already exists: " + request.getName()
            );
        }

        Category category = findCategoryById(request.getCategoryId());

        if (!category.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot add a service to an inactive category"
            );
        }

        Service service = new Service();
        service.setName(request.getName().trim());
        service.setDescription(request.getDescription());
        service.setPrice(request.getPrice());
        service.setCategory(category);
        service.setStatus(ServiceStatus.ACTIVE);

        Service savedService = serviceRepository.save(service);

        return mapToResponse(savedService);
    }

    @Transactional(readOnly = true)
    public List<ServiceResponse> getAllServices() {

        return serviceRepository.findByStatus(ServiceStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ServiceResponse getServiceById(Long id) {

        Service service = findServiceById(id);

        return mapToResponse(service);
    }

    @Transactional(readOnly = true)
    public List<ServiceResponse> getServicesByCategory(Long categoryId) {

        findCategoryById(categoryId);

        return serviceRepository
                .findByCategoryIdAndStatus(categoryId, ServiceStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ServiceResponse updateService(
            Long id,
            ServiceRequest request
    ) {

        Service service = findServiceById(id);

        serviceRepository.findByNameIgnoreCase(request.getName())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new DuplicateResourceException(
                            "Service name already exists: " + request.getName()
                    );
                });

        Category category = findCategoryById(request.getCategoryId());

        if (!category.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot assign a service to an inactive category"
            );
        }

        service.setName(request.getName().trim());
        service.setDescription(request.getDescription());
        service.setPrice(request.getPrice());
        service.setCategory(category);

        Service updatedService = serviceRepository.save(service);

        return mapToResponse(updatedService);
    }

    public void deactivateService(Long id) {

        Service service = findServiceById(id);

        service.setStatus(ServiceStatus.INACTIVE);

        serviceRepository.save(service);
    }

    // Activate an inactive service
    public void activateService(Long id) {

        Service service = findServiceById(id);

        Category category = service.getCategory();

        if (!category.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot activate a service under an inactive category"
            );
        }

        service.setStatus(ServiceStatus.ACTIVE);

        serviceRepository.save(service);
    }

    private Service findServiceById(Long id) {

        return serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Service not found with ID: " + id
                ));
    }

    private Category findCategoryById(Long id) {

        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with ID: " + id
                ));
    }

    private ServiceResponse mapToResponse(Service service) {

        return new ServiceResponse(
                service.getId(),
                service.getName(),
                service.getDescription(),
                service.getPrice(),
                service.getStatus(),
                service.getCategory().getId(),
                service.getCategory().getName(),
                service.getCreatedAt(),
                service.getUpdatedAt()
        );
    }
}
