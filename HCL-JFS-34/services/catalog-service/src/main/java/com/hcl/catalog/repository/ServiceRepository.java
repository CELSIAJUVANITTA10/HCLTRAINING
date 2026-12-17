
package com.hcl.catalog.repository;

import com.hcl.catalog.entity.Service;
import com.hcl.catalog.enums.ServiceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ServiceRepository extends JpaRepository<Service, Long> {

    Optional<Service> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);

    List<Service> findByStatus(ServiceStatus status);

    List<Service> findByCategoryId(Long categoryId);

    List<Service> findByCategoryIdAndStatus(
            Long categoryId,
            ServiceStatus status
    );
}
