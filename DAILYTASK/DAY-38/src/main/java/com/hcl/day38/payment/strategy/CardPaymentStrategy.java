package com.hcl.day38.payment.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("CARD")
public class CardPaymentStrategy implements PaymentStrategy {
    @Override public String provider() { return "CARD"; }
    @Override public String pay(BigDecimal amount, String reference) {
        return "Card payment accepted for " + amount + " (" + reference + ")";
    }
}
