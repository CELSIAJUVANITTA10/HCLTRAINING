package com.hcl.day38.solid.violations;

// OCP violation: every new discount type requires modifying this method.
public class OcpViolation {
    public double apply(String type, double amount) {
        if ("STUDENT".equals(type)) return amount * 0.90;
        if ("FESTIVAL".equals(type)) return amount * 0.80;
        return amount;
    }
}
