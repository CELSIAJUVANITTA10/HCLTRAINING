package com.hcl.day38.solid.violations;

// SRP violation: this class calculates, formats, and persists an invoice.
public class SrpViolation {
    public double total(double price, int quantity) { return price * quantity * 1.18; }
    public String format(double total) { return "INVOICE TOTAL: Rs." + total; }
    public void save(String invoice) { System.out.println("Saving invoice: " + invoice); }
}
