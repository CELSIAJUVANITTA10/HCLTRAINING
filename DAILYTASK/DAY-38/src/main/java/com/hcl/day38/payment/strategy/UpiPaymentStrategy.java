package com.hcl.day38.payment.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("UPI")
public class UpiPaymentStrategy implements PaymentStrategy {
    @Override public String provider() { return "UPI"; }
    @Override public String pay(BigDecimal amount, String reference) {
        return "UPI payment accepted for " + amount + " (" + reference + ")";
    }
}
