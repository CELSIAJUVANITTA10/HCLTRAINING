
package com.hcl.booking.repository;

import com.hcl.booking.entity.Booking;
import com.hcl.booking.entity.BookingStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Get bookings belonging to a customer
    Page<Booking> findByCustomerId(Long customerId, Pageable pageable);

    // Get bookings assigned to a provider
    Page<Booking> findByProviderId(Long providerId, Pageable pageable);

    // Get bookings by status
    Page<Booking> findByStatus(BookingStatus status, Pageable pageable);

    // Get customer bookings filtered by status
    Page<Booking> findByCustomerIdAndStatus(
            Long customerId,
            BookingStatus status,
            Pageable pageable
    );

    // Get provider bookings filtered by status
    Page<Booking> findByProviderIdAndStatus(
            Long providerId,
            BookingStatus status,
            Pageable pageable
    );
}
