package com.hcl.assignment10;

import java.math.BigDecimal;

public class StudentRegistrationService {

    private final StudentValidator validator;
    private final StudentRepository repository;
    private final EmailSender emailSender;
    private final FeeDiscountStrategy discountStrategy;

    public StudentRegistrationService(StudentValidator validator,
                                      StudentRepository repository,
                                      EmailSender emailSender,
                                      FeeDiscountStrategy discountStrategy) {
        this.validator = validator;
        this.repository = repository;
        this.emailSender = emailSender;
        this.discountStrategy = discountStrategy;
    }

    public BigDecimal register(StudentRegistrationRequest request) {
        validator.validate(request);
        BigDecimal finalFee = discountStrategy.applyDiscount(request.baseFee());
        repository.save(request.name().trim(), request.email().trim(), finalFee);
        emailSender.sendWelcomeEmail(request.email().trim(), request.name().trim());
        return finalFee;
    }
}
