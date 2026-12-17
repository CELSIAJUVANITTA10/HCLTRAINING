package com.hcl.booking.service;

import com.hcl.booking.client.CatalogServiceClient;
import com.hcl.booking.client.CatalogServiceResponse;
import com.hcl.booking.dto.BookingRequest;
import com.hcl.booking.dto.BookingResponse;
import com.hcl.booking.entity.Booking;
import com.hcl.booking.entity.BookingStatus;
import com.hcl.booking.exception.InvalidBookingException;
import com.hcl.booking.exception.ResourceNotFoundException;
import com.hcl.booking.repository.BookingRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CatalogServiceClient catalogServiceClient;

    public BookingService(
            BookingRepository bookingRepository,
            CatalogServiceClient catalogServiceClient) {
        this.bookingRepository = bookingRepository;
        this.catalogServiceClient = catalogServiceClient;
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest request) {

        CatalogServiceResponse catalogService =
                catalogServiceClient.getServiceById(request.getServiceId());

        if (catalogService == null
                || !"ACTIVE".equalsIgnoreCase(catalogService.getStatus())) {
            throw new InvalidBookingException(
                    "This service is currently inactive and cannot be booked");
        }

        BigDecimal price = catalogService.getPrice();

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidBookingException(
                    "The service has an invalid price");
        }

        Booking booking = new Booking();
        booking.setCustomerId(request.getCustomerId());
        booking.setServiceId(request.getServiceId());
        booking.setServiceAddress(request.getServiceAddress());
        booking.setScheduledAt(request.getScheduledAt());
        booking.setDescription(request.getDescription());
        booking.setQuotedPrice(price);
        booking.setProviderId(null);
        booking.setStatus(BookingStatus.PENDING);

        Booking savedBooking = bookingRepository.save(booking);

        return convertToResponse(savedBooking);
    }

    // Get all bookings with pagination
    public Page<BookingResponse> getAllBookings(
            int page, int size, String sortBy, String direction) {

        Pageable pageable = createPageable(page, size, sortBy, direction);

        return bookingRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    // Get booking by ID
    public BookingResponse getBookingById(Long id) {
        Booking booking = getBookingEntity(id);
        return convertToResponse(booking);
    }

    // Get customer bookings with pagination
    public Page<BookingResponse> getBookingsByCustomer(
            Long customerId, int page, int size) {

        Pageable pageable = createPageable(
                page, size, "createdAt", "desc");

        return bookingRepository.findByCustomerId(customerId, pageable)
                .map(this::convertToResponse);
    }

    // Get provider bookings with pagination
    public Page<BookingResponse> getBookingsByProvider(
            Long providerId, int page, int size) {

        Pageable pageable = createPageable(
                page, size, "createdAt", "desc");

        return bookingRepository.findByProviderId(providerId, pageable)
                .map(this::convertToResponse);
    }

    // Get bookings by status with pagination
    public Page<BookingResponse> getBookingsByStatus(
            BookingStatus status, int page, int size) {

        Pageable pageable = createPageable(
                page, size, "createdAt", "desc");

        return bookingRepository.findByStatus(status, pageable)
                .map(this::convertToResponse);
    }

    // Create pagination safely
    private Pageable createPageable(
            int page, int size, String sortBy, String direction) {

        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page number cannot be negative");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page size must be between 1 and 100");
        }

        // Prevent sorting by invalid entity fields
        if (!"createdAt".equals(sortBy)
                && !"updatedAt".equals(sortBy)
                && !"scheduledAt".equals(sortBy)
                && !"id".equals(sortBy)
                && !"quotedPrice".equals(sortBy)) {
            throw new IllegalArgumentException(
                    "Invalid sort field");
        }

        Sort sort = "asc".equalsIgnoreCase(direction)
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        return PageRequest.of(page, size, sort);
    }

    private Booking getBookingEntity(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Booking not found with ID: " + id));
    }

    private BookingResponse convertToResponse(Booking booking) {

        BookingResponse response = new BookingResponse();

        response.setId(booking.getId());
        response.setCustomerId(booking.getCustomerId());
        response.setServiceId(booking.getServiceId());
        response.setProviderId(booking.getProviderId());
        response.setServiceAddress(booking.getServiceAddress());
        response.setScheduledAt(booking.getScheduledAt());
        response.setQuotedPrice(booking.getQuotedPrice());
        response.setStatus(booking.getStatus());
        response.setDescription(booking.getDescription());
        response.setCreatedAt(booking.getCreatedAt());
        response.setUpdatedAt(booking.getUpdatedAt());

        return response;
    }
}
