package com.hcl.day38.payment.receipt;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

// Builder keeps receipt construction readable as optional fields are added.
public class ReceiptBuilder {
    private String receiptId = UUID.randomUUID().toString();
    private String provider;
    private BigDecimal amount;
    private String paymentReference;
    private Instant createdAt = Instant.now();
    public ReceiptBuilder receiptId(String value) { this.receiptId = value; return this; }
    public ReceiptBuilder provider(String value) { this.provider = value; return this; }
    public ReceiptBuilder amount(BigDecimal value) { this.amount = value; return this; }
    public ReceiptBuilder paymentReference(String value) { this.paymentReference = value; return this; }
    public ReceiptBuilder createdAt(Instant value) { this.createdAt = value; return this; }
    public Receipt build() {
        if (provider == null || provider.isBlank()) throw new IllegalStateException("provider is required");
        if (amount == null || amount.signum() <= 0) throw new IllegalStateException("amount must be positive");
        if (paymentReference == null || paymentReference.isBlank()) throw new IllegalStateException("paymentReference is required");
        return new Receipt(receiptId, provider, amount, paymentReference, createdAt);
    }
}
