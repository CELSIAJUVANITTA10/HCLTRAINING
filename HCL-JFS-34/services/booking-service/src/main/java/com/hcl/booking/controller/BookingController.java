package com.hcl.booking.controller;

import com.hcl.booking.dto.BookingRequest;
import com.hcl.booking.dto.BookingResponse;
import com.hcl.booking.entity.BookingStatus;
import com.hcl.booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Create a new booking
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @Valid @RequestBody BookingRequest request) {

        BookingResponse response =
                bookingService.createBooking(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all bookings with pagination
    @GetMapping
    public ResponseEntity<Page<BookingResponse>> getAllBookings(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        return ResponseEntity.ok(
                bookingService.getAllBookings(
                        page, size, sortBy, direction)
        );
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<BookingResponse> getBookingById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                bookingService.getBookingById(id)
        );
    }

    // Get customer bookings with pagination
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<Page<BookingResponse>> getBookingsByCustomer(
            @PathVariable Long customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        return ResponseEntity.ok(
                bookingService.getBookingsByCustomer(
                        customerId, page, size)
        );
    }

    // Get provider bookings with pagination
    @GetMapping("/provider/{providerId}")
    public ResponseEntity<Page<BookingResponse>> getBookingsByProvider(
            @PathVariable Long providerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        return ResponseEntity.ok(
                bookingService.getBookingsByProvider(
                        providerId, page, size)
        );
    }

    // Get bookings by status with pagination
    @GetMapping("/status/{status}")
    public ResponseEntity<Page<BookingResponse>> getBookingsByStatus(
            @PathVariable BookingStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        return ResponseEntity.ok(
                bookingService.getBookingsByStatus(
                        status, page, size)
        );
    }
}
