package com.hcl.assignment10;

import java.math.BigDecimal;

public record StudentRegistrationRequest(String name, String email, BigDecimal baseFee) {
}
