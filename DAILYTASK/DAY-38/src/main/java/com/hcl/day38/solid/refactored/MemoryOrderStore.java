package com.hcl.day38.solid.refactored;

import java.util.ArrayList;
import java.util.List;

public class MemoryOrderStore implements OrderStore {
    private final List<String> orders = new ArrayList<>();
    @Override public void save(String order) { orders.add(order); }
    public List<String> findAll() { return List.copyOf(orders); }
}
