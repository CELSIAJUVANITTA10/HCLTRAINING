package com.day35.refactoring.domain;

import java.util.Map;

public record Inventory(Map<String, Integer> availableUnits) {
    public Inventory {
        availableUnits = Map.copyOf(availableUnits);
    }
}
