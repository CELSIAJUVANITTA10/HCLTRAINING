package com.hcl.assignment10;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StudentRegistrationServiceTest {

    @Test
    void register_withMeritStrategy_applies20PercentDiscountAndNotifies() {
        List<String> saved = new ArrayList<>();
        List<String> emails = new ArrayList<>();

        StudentRepository repo = (name, email, fee) -> saved.add(name + ":" + fee);
        EmailSender sender = (email, name) -> emails.add(email);

        StudentRegistrationService service = new StudentRegistrationService(
                new StudentValidator(), repo, sender, new MeritDiscountStrategy());

        BigDecimal finalFee = service.register(
                new StudentRegistrationRequest("Aarav", "aarav@school.com", new BigDecimal("1000.00")));

        assertEquals(new BigDecimal("800.00"), finalFee);
        assertEquals(List.of("Aarav:800.00"), saved);
        assertEquals(List.of("aarav@school.com"), emails);
    }

    @Test
    void register_withSiblingStrategy_applies10PercentDiscount() {
        StudentRepository repo = (name, email, fee) -> {};
        EmailSender sender = (email, name) -> {};

        StudentRegistrationService service = new StudentRegistrationService(
                new StudentValidator(), repo, sender, new SiblingDiscountStrategy());

        BigDecimal finalFee = service.register(
                new StudentRegistrationRequest("Diya", "diya@school.com", new BigDecimal("1000.00")));

        assertEquals(new BigDecimal("900.00"), finalFee);
    }

    @Test
    void register_invalidRequest_throwsWithoutCallingRepository() {
        List<String> saved = new ArrayList<>();
        StudentRepository repo = (name, email, fee) -> saved.add(name);
        EmailSender sender = (email, name) -> {};

        StudentRegistrationService service = new StudentRegistrationService(
                new StudentValidator(), repo, sender, new MeritDiscountStrategy());

        assertThrows(IllegalArgumentException.class, () -> service.register(
                new StudentRegistrationRequest("", "bad-email", new BigDecimal("100.00"))));
        assertEquals(0, saved.size());
    }
}
