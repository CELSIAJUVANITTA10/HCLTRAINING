package com.day35.refactoring.legacy;

import com.day35.refactoring.domain.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Intentionally procedural baseline. In a real exercise, this is the method
 * you would receive from the trainer and progressively refactor.
 */
public class LegacyOrderProcessor {
    public ProcessingResult process(Order order, Inventory inventory) {
        if (order == null) return reject("Order is required");
        if (order.orderId() == null || order.orderId().isBlank()) return reject("Order ID is required");
        if (order.customer() == null || order.customer().name() == null || order.customer().name().isBlank())
            return reject("Customer is required");
        if (order.items() == null || order.items().isEmpty()) return reject("Order must contain at least one item");
        for (OrderItem item : order.items()) {
            if (item.name() == null || item.name().isBlank()) return reject("Item name is required");
            if (item.quantity() <= 0) return reject("Item quantity must be positive");
            if (item.unitPrice() == null || item.unitPrice().signum() < 0) return reject("Item price cannot be negative");
        }
        if (inventory == null) return reject("Inventory is required");

        for (OrderItem item : order.items()) {
            int available = inventory.availableUnits().getOrDefault(item.name(), 0);
            if (available < item.quantity()) return reject("Insufficient stock for " + item.name());
        }

        BigDecimal subtotal = BigDecimal.ZERO;
        for (OrderItem item : order.items()) {
            BigDecimal line = item.unitPrice().multiply(BigDecimal.valueOf(item.quantity()));
            subtotal = subtotal.add(line);
        }
        subtotal = subtotal.setScale(2, RoundingMode.HALF_UP);

        BigDecimal discountRate = BigDecimal.ZERO;
        if (order.customer().membership() == Customer.Membership.GOLD) {
            discountRate = new BigDecimal("0.10");
        } else if (order.customer().membership() == Customer.Membership.SILVER) {
            discountRate = new BigDecimal("0.05");
        } else if (order.customer().membership() == Customer.Membership.REGULAR) {
            discountRate = BigDecimal.ZERO;
        }
        if ("SAVE10".equalsIgnoreCase(order.couponCode())) {
            discountRate = discountRate.add(new BigDecimal("0.10"));
        }

        BigDecimal discount = subtotal.multiply(discountRate);
        if (discount.compareTo(subtotal) > 0) discount = subtotal;
        discount = discount.setScale(2, RoundingMode.HALF_UP);
        BigDecimal taxable = subtotal.subtract(discount);
        BigDecimal tax = taxable.multiply(new BigDecimal("0.08")).setScale(2, RoundingMode.HALF_UP);

        BigDecimal delivery;
        if (taxable.compareTo(new BigDecimal("100.00")) >= 0) {
            delivery = BigDecimal.ZERO.setScale(2);
        } else if (order.expressDelivery()) {
            delivery = new BigDecimal("15.00");
        } else {
            delivery = new BigDecimal("5.00");
        }

        BigDecimal total = taxable.add(tax).add(delivery).setScale(2, RoundingMode.HALF_UP);
        StringBuilder receipt = new StringBuilder();
        receipt.append("ORDER ").append(order.orderId()).append("\n");
        receipt.append("CUSTOMER ").append(order.customer().name()).append("\n");
        receipt.append("SUBTOTAL ").append(subtotal.toPlainString()).append("\n");
        receipt.append("DISCOUNT ").append(discount.toPlainString()).append("\n");
        receipt.append("TAX ").append(tax.toPlainString()).append("\n");
        receipt.append("SHIPPING ").append(delivery.toPlainString()).append("\n");
        receipt.append("TOTAL ").append(total.toPlainString());

        return new ProcessingResult(true, receipt.toString(), total, "Order processed");
    }

    private ProcessingResult reject(String message) {
        return new ProcessingResult(false, "", BigDecimal.ZERO.setScale(2), message);
    }
}
