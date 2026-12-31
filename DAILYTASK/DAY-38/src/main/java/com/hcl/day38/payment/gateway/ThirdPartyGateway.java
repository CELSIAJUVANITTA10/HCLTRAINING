package com.hcl.day38.payment.gateway;

import java.math.BigDecimal;

// Simulates a vendor SDK whose API does not match our PaymentStrategy interface.
public class ThirdPartyGateway {
    public String makeCharge(String customerToken, BigDecimal rupees) {
        return "FAKE-GATEWAY-OK:" + customerToken + ":" + rupees;
    }
}
