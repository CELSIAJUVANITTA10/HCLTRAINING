package com.day35.refactoring.service;

import java.math.BigDecimal;

public class ShippingService {
    public BigDecimal calculate(BigDecimal afterDiscount, boolean express) {
        if (afterDiscount.compareTo(new BigDecimal("100.00")) >= 0) return BigDecimal.ZERO.setScale(2);
        return express ? new BigDecimal("15.00") : new BigDecimal("5.00");
    }
}
