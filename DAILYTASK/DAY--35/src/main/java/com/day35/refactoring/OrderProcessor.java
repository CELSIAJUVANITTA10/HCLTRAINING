package com.day35.refactoring;

import com.day35.refactoring.domain.*;
import com.day35.refactoring.service.*;
import java.math.BigDecimal;

public class OrderProcessor {
    private final OrderValidator validator = new OrderValidator();
    private final PricingService pricing = new PricingService();
    private final StockService stock = new StockService();
    private final ShippingService shipping = new ShippingService();
    private final ReceiptFormatter formatter = new ReceiptFormatter();

    public ProcessingResult process(Order order, Inventory inventory) {
        String validationError = validator.validate(order);
        if (validationError != null) return rejected(validationError);
        if (inventory == null) return rejected("Inventory is required");

        String stockError = stock.check(order, inventory);
        if (stockError != null) return rejected(stockError);

        BigDecimal subtotal = pricing.money(pricing.subtotal(order));
        BigDecimal discount = pricing.discount(order, subtotal);
        BigDecimal taxable = subtotal.subtract(discount);
        BigDecimal tax = pricing.tax(taxable);
        BigDecimal delivery = shipping.calculate(taxable, order.expressDelivery());
        BigDecimal total = pricing.money(taxable.add(tax).add(delivery));
        String receipt = formatter.format(order, subtotal, discount, tax, delivery, total);
        return new ProcessingResult(true, receipt, total, "Order processed");
    }

    private ProcessingResult rejected(String message) {
        return new ProcessingResult(false, "", BigDecimal.ZERO.setScale(2), message);
    }
}
