package com.hcl.day38.payment.gateway;

import com.hcl.day38.payment.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component("GATEWAY")
public class GatewayPaymentAdapter implements PaymentStrategy {
    private final ThirdPartyGateway gateway = new ThirdPartyGateway();
    @Override public String provider() { return "GATEWAY"; }
    @Override public String pay(BigDecimal amount, String reference) {
        // Adapt our reference into the third-party SDK's customer-token parameter.
        return gateway.makeCharge(reference, amount);
    }
}
