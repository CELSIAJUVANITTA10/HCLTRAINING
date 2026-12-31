package com.hcl.day38.payment.receipt;

import java.math.BigDecimal;
import java.time.Instant;

public record Receipt(String receiptId, String provider, BigDecimal amount, String paymentReference, Instant createdAt) {
    @Override public String toString() {
        return "Receipt{" + "receiptId='" + receiptId + '\'' + ", provider='" + provider + '\'' +
                ", amount=" + amount + ", paymentReference='" + paymentReference + '\'' + ", createdAt=" + createdAt + '}';
    }
}
