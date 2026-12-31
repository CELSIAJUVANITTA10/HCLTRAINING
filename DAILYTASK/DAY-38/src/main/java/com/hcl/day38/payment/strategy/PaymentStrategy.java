package com.hcl.day38.payment.strategy;

import java.math.BigDecimal;

public interface PaymentStrategy {
    String provider();
    String pay(BigDecimal amount, String reference);
}
