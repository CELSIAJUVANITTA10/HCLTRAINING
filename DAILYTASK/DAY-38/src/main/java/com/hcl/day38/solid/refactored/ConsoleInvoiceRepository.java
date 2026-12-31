package com.hcl.day38.solid.refactored;

public class ConsoleInvoiceRepository implements InvoiceRepository {
    @Override public void save(String invoice) { System.out.println("Saving invoice: " + invoice); }
}
