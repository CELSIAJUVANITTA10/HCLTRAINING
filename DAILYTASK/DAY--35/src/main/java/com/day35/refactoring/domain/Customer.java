package com.day35.refactoring.domain;

public record Customer(String name, Membership membership) {
    public enum Membership { REGULAR, SILVER, GOLD }
}
