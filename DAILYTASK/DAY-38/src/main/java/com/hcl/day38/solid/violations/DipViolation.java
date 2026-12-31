package com.hcl.day38.solid.violations;

// DIP violation: high-level OrderService directly constructs a low-level MySqlDatabase.
public class DipViolation {
    static class MySqlDatabase { void save(String order) { System.out.println("MySQL: " + order); } }
    static class OrderService {
        private final MySqlDatabase database = new MySqlDatabase();
        void place(String order) { database.save(order); }
    }
}
