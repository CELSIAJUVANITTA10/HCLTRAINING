package com.hcl.day38.solid.refactored;

public class FestivalDiscount implements DiscountPolicy {
    @Override public double apply(double amount) { return amount * 0.80; }
}
