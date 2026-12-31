package com.hcl.day38;

import com.hcl.day38.solid.refactored.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SolidClinicTest {
    @Test void srpSeparatesCalculationFromFormatting() {
        double total = new SrpInvoice().calculateTotal(100, 2);
        assertEquals(236.0, total, 0.001);
        assertEquals("INVOICE TOTAL: Rs.236.0", new InvoiceFormatter().format(total));
    }
    @Test void ocpAddsDiscountWithoutChangingExistingPolicy() {
        assertEquals(90.0, new StudentDiscount().apply(100), 0.001);
        assertEquals(80.0, new FestivalDiscount().apply(100), 0.001);
    }
    @Test void lspUsesIndependentShapeContracts() {
        Shape rectangle = new Rectangle(4, 5); Shape square = new Square(4);
        assertEquals(20, rectangle.area()); assertEquals(16, square.area());
    }
    @Test void ispAllowsBasicPrinterToImplementOnlyPrinting() { assertDoesNotThrow(() -> new BasicPrinter().print()); }
    @Test void dipInjectsAnAbstraction() {
        MemoryOrderStore store = new MemoryOrderStore();
        new OrderService(store).place("ORD-101");
        assertEquals(java.util.List.of("ORD-101"), store.findAll());
    }
}
