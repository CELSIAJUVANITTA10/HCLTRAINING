package com.hcl;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FeeCalculator {

    private static final BigDecimal RATE = new BigDecimal("0.02");
    private static final BigDecimal MINIMUM_FEE = new BigDecimal("1.00");
    private static final BigDecimal MAXIMUM_FEE = new BigDecimal("50.00");

    public BigDecimal calculateFee(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        BigDecimal fee = amount.multiply(RATE);

        if (fee.compareTo(MINIMUM_FEE) < 0) {
            fee = MINIMUM_FEE;
        }

        if (fee.compareTo(MAXIMUM_FEE) > 0) {
            fee = MAXIMUM_FEE;
        }

        return fee.setScale(2, RoundingMode.HALF_UP);
    }
}
