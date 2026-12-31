package com.day35.refactoring.domain;

import java.util.List;

public record Order(String orderId, Customer customer, List<OrderItem> items,
                    boolean expressDelivery, String couponCode) {
    public Order {
        items = List.copyOf(items);
    }
}
