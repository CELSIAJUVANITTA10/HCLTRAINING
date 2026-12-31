package com.hcl.day38.solid.refactored;

public class OrderService {
    private final OrderStore store;
    public OrderService(OrderStore store) { this.store = store; }
    public void place(String order) { store.save(order); }
}
