package com.hcl.day38.solid.violations;

// ISP violation: a basic printer is forced to implement scan and fax.
public class IspViolation {
    interface MultiFunctionDevice { void print(); void scan(); void fax(); }
    static class BasicPrinter implements MultiFunctionDevice {
        public void print() { System.out.println("Printing"); }
        public void scan() { throw new UnsupportedOperationException("No scanner"); }
        public void fax() { throw new UnsupportedOperationException("No fax"); }
    }
}
