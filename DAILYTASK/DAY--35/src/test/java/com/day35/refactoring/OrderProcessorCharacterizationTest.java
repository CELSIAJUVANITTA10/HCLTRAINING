package com.day35.refactoring;

import com.day35.refactoring.domain.*;
import com.day35.refactoring.legacy.LegacyOrderProcessor;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class OrderProcessorCharacterizationTest {
    private final LegacyOrderProcessor legacy = new LegacyOrderProcessor();
    private final OrderProcessor refactored = new OrderProcessor();
    private final Inventory inventory = new Inventory(Map.of("Keyboard", 10, "Mouse", 20));

    @Test
    void regularCustomerStandardDeliveryMatchesLegacy() {
        assertSameBehaviour(order(Customer.Membership.REGULAR, false, null), inventory);
    }

    @Test
    void goldCustomerCouponExpressDeliveryMatchesLegacy() {
        assertSameBehaviour(order(Customer.Membership.GOLD, true, "SAVE10"), inventory);
    }

    @Test
    void silverCustomerMatchesLegacy() {
        assertSameBehaviour(order(Customer.Membership.SILVER, false, "unknown"), inventory);
    }

    @Test
    void insufficientStockMatchesLegacy() {
        Order order = new Order("D35-404", new Customer("Celsia", Customer.Membership.GOLD),
                List.of(new OrderItem("Keyboard", 99, new BigDecimal("20.00"))), false, null);
        assertSameBehaviour(order, inventory);
    }

    @Test
    void invalidOrderMatchesLegacy() {
        Order order = new Order("", new Customer("Celsia", Customer.Membership.REGULAR),
                List.of(new OrderItem("Mouse", 1, new BigDecimal("10.00"))), false, null);
        assertSameBehaviour(order, inventory);
    }

    private void assertSameBehaviour(Order order, Inventory stock) {
        assertEquals(legacy.process(order, stock), refactored.process(order, stock));
    }

    private Order order(Customer.Membership membership, boolean express, String coupon) {
        return new Order("D35-101", new Customer("Celsia", membership),
                List.of(new OrderItem("Keyboard", 2, new BigDecimal("25.00")),
                        new OrderItem("Mouse", 1, new BigDecimal("10.00"))), express, coupon);
    }
}
