package com.hcl.day38;

import com.hcl.day38.payment.factory.PaymentProviderFactory;
import com.hcl.day38.payment.strategy.*;
import com.hcl.day38.payment.gateway.GatewayPaymentAdapter;
import com.hcl.day38.payment.receipt.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class PaymentPatternTest {
    @Test void strategyMapAndFactorySelectProvider() {
        PaymentProviderFactory factory = new PaymentProviderFactory(Map.of(
                "CARD", new CardPaymentStrategy(), "UPI", new UpiPaymentStrategy(), "GATEWAY", new GatewayPaymentAdapter()));
        assertEquals("UPI", factory.get("upi").provider());
        assertThrows(IllegalArgumentException.class, () -> factory.get("CASH"));
    }
    @Test void adapterTranslatesToFakeGatewayApi() {
        String result = new GatewayPaymentAdapter().pay(new BigDecimal("250.00"), "REF-9");
        assertTrue(result.contains("FAKE-GATEWAY-OK:REF-9:250.00"));
    }
    @Test void builderCreatesValidatedReceipt() {
        Receipt receipt = new ReceiptBuilder().provider("UPI").amount(new BigDecimal("250.00"))
                .paymentReference("REF-9").build();
        assertEquals("UPI", receipt.provider()); assertEquals(new BigDecimal("250.00"), receipt.amount());
        assertThrows(IllegalStateException.class, () -> new ReceiptBuilder().build());
    }
}
