package com.hcl.day38.payment.factory;

import com.hcl.day38.payment.strategy.PaymentStrategy;
import org.springframework.stereotype.Component;
import java.util.Map;

// Spring injects all PaymentStrategy beans into this map using bean names as keys.
@Component
public class PaymentProviderFactory {
    private final Map<String, PaymentStrategy> strategies;
    public PaymentProviderFactory(Map<String, PaymentStrategy> strategies) { this.strategies = strategies; }
    public PaymentStrategy get(String provider) {
        PaymentStrategy strategy = strategies.get(provider.toUpperCase());
        if (strategy == null) throw new IllegalArgumentException("Unsupported payment provider: " + provider);
        return strategy;
    }
}
