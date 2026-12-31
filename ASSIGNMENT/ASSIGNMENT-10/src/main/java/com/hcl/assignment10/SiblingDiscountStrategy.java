package com.hcl.assignment10;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SiblingDiscountStrategy implements FeeDiscountStrategy {

    private static final BigDecimal RATE = new BigDecimal("0.90");

    @Override
    public BigDecimal applyDiscount(BigDecimal baseFee) {
        return baseFee.multiply(RATE).setScale(2, RoundingMode.HALF_UP);
    }
}
