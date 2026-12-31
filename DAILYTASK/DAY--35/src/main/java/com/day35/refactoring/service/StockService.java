package com.day35.refactoring.service;

import com.day35.refactoring.domain.*;

public class StockService {
    public String check(Order order, Inventory inventory) {
        for (OrderItem item : order.items()) {
            int available = inventory.availableUnits().getOrDefault(item.name(), 0);
            if (available < item.quantity()) return "Insufficient stock for " + item.name();
        }
        return null;
    }
}
