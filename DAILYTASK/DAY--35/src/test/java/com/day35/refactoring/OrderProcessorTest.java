package com.day35.refactoring;

import com.day35.refactoring.domain.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class OrderProcessorTest {
    private final OrderProcessor processor = new OrderProcessor();

    @Test
    void calculatesGoldDiscountCouponTaxAndFreeShipping() {
        Order order = new Order("D35-200", new Customer("Alex", Customer.Membership.GOLD),
                List.of(new OrderItem("Laptop", 2, new BigDecimal("70.00"))), false, "SAVE10");
        Inventory stock = new Inventory(Map.of("Laptop", 5));

        ProcessingResult result = processor.process(order, stock);

        assertTrue(result.accepted());
        assertEquals(new BigDecimal("120.96"), result.total());
        assertTrue(result.receipt().contains("DISCOUNT 24.00"));
        assertTrue(result.receipt().contains("SHIPPING 0.00"));
    }

    @Test
    void rejectsMissingInventory() {
        Order order = new Order("D35-201", new Customer("Alex", Customer.Membership.REGULAR),
                List.of(new OrderItem("Book", 1, new BigDecimal("10.00"))), false, null);

        ProcessingResult result = processor.process(order, null);

        assertFalse(result.accepted());
        assertEquals("Inventory is required", result.message());
    }
}
