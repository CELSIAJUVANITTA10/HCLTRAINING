package com.hcl.day38.payment;

import com.hcl.day38.payment.factory.PaymentProviderFactory;
import com.hcl.day38.payment.receipt.Receipt;
import com.hcl.day38.payment.receipt.ReceiptBuilder;
import com.hcl.day38.payment.strategy.PaymentStrategy;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

@Service
public class PaymentService {
    private final PaymentProviderFactory factory;
    public PaymentService(PaymentProviderFactory factory) { this.factory = factory; }
    public Receipt pay(String provider, BigDecimal amount, String reference) {
        if (amount == null || amount.signum() <= 0) throw new IllegalArgumentException("amount must be positive");
        PaymentStrategy strategy = factory.get(provider);
        strategy.pay(amount, reference);
        return new ReceiptBuilder().provider(strategy.provider()).amount(amount)
                .paymentReference(reference).build();
    }
}
