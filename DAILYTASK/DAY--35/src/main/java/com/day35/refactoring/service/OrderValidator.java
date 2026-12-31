package com.day35.refactoring.service;

import com.day35.refactoring.domain.*;

public class OrderValidator {
    public String validate(Order order) {
        if (order == null) return "Order is required";
        if (order.orderId() == null || order.orderId().isBlank()) return "Order ID is required";
        if (order.customer() == null || order.customer().name() == null || order.customer().name().isBlank())
            return "Customer is required";
        if (order.items() == null || order.items().isEmpty()) return "Order must contain at least one item";
        for (OrderItem item : order.items()) {
            if (item.name() == null || item.name().isBlank()) return "Item name is required";
            if (item.quantity() <= 0) return "Item quantity must be positive";
            if (item.unitPrice() == null || item.unitPrice().signum() < 0) return "Item price cannot be negative";
        }
        return null;
    }
}
