
package com.hcl.provider.repository;

import com.hcl.provider.entity.Provider;
import com.hcl.provider.entity.ProviderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProviderRepository extends JpaRepository<Provider, Long> {

    Optional<Provider> findByUserId(Long userId);

    Optional<Provider> findByEmail(String email);

    Optional<Provider> findByPhone(String phone);

    boolean existsByUserId(Long userId);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    List<Provider> findByStatus(ProviderStatus status);

    List<Provider> findByVerified(boolean verified);

    List<Provider> findByAvailable(boolean available);
}
