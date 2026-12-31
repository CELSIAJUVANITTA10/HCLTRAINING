package com.day35.refactoring.service;

import com.day35.refactoring.domain.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PricingService {
    public BigDecimal subtotal(Order order) {
        return order.items().stream()
                .map(i -> i.unitPrice().multiply(BigDecimal.valueOf(i.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal discount(Order order, BigDecimal subtotal) {
        BigDecimal rate = switch (order.customer().membership()) {
            case GOLD -> new BigDecimal("0.10");
            case SILVER -> new BigDecimal("0.05");
            case REGULAR -> BigDecimal.ZERO;
        };
        if ("SAVE10".equalsIgnoreCase(order.couponCode())) rate = rate.add(new BigDecimal("0.10"));
        return subtotal.multiply(rate).min(subtotal).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal tax(BigDecimal taxableAmount) {
        return taxableAmount.multiply(new BigDecimal("0.08")).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
