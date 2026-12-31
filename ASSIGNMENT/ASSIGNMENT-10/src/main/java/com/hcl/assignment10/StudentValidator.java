package com.hcl.assignment10;

import java.math.BigDecimal;

public class StudentValidator {

    public void validate(StudentRegistrationRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }
        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        if (request.email() == null || !request.email().contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }
        if (request.baseFee() == null || request.baseFee().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Base fee must be positive");
        }
    }
}
