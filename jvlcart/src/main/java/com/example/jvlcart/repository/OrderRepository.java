package com.example.jvlcart.repository;

import java.util.Optional;

import com.example.jvlcart.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
    Optional<Order> findByReferenceId(String referenceId);

}
