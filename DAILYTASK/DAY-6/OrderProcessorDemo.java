
import java.util.HashMap;
import java.util.Map;

// 1. Custom Checked Exception
class InsufficientStockException extends Exception {

    public InsufficientStockException(String message) {
        super(message);
    }

    // Constructor for exception chaining
    public InsufficientStockException(String message, Throwable cause) {
        super(message, cause);
    }
}

// 2. Custom Unchecked Exception
class InvalidQuantityException extends RuntimeException {

    public InvalidQuantityException(String message) {
        super(message);
    }

    // Constructor for exception chaining
    public InvalidQuantityException(String message, Throwable cause) {
        super(message, cause);
    }
}

// 3. Order Processor Class
class OrderProcessor {

    private Map<String, Integer> stock = new HashMap<>();

    // Constructor: Initialize stock
    public OrderProcessor() {
        stock.put("Laptop", 5);
        stock.put("Mobile", 10);
        stock.put("Headphones", 15);
    }

    // Process order
    public void processOrder(String product, int quantity)
            throws InsufficientStockException {

        try {

            // Validate quantity
            if (quantity <= 0) {
                throw new InvalidQuantityException(
                        "Quantity must be greater than zero");
            }

            // Check product availability
            if (!stock.containsKey(product)) {
                throw new IllegalArgumentException(
                        "Product does not exist: " + product);
            }

            int availableStock = stock.get(product);

            // Check stock availability
            if (quantity > availableStock) {

                throw new InsufficientStockException(
                        "Insufficient stock! Available: " + availableStock);
            }

            // Reduce stock
            stock.put(product, availableStock - quantity);

            System.out.println("Order placed successfully!");
            System.out.println("Product: " + product);
            System.out.println("Quantity: " + quantity);
            System.out.println("Remaining stock: "
                    + stock.get(product));

        } catch (IllegalArgumentException e) {

            // Exception chaining
            throw new InsufficientStockException(
                    "Unable to process order for product: " + product, e);

        } finally {

            // Audit always executes
            System.out.println("[AUDIT] Order processing attempted for "
                    + product + ", quantity: " + quantity);
        }
    }
}

// 4. Main Class
public class OrderProcessorDemo {

    public static void main(String[] args) {

        OrderProcessor processor = new OrderProcessor();

        System.out.println("===== ORDER 1 =====");

        try {
            processor.processOrder("Laptop", 2);

        } catch (InsufficientStockException e) {
            System.out.println("Order failed: " + e.getMessage());
        }

        System.out.println("\n===== ORDER 2 =====");

        try {
            processor.processOrder("Mobile", 20);

        } catch (InsufficientStockException e) {
            System.out.println("Order failed: " + e.getMessage());
        }

        System.out.println("\n===== ORDER 3 =====");

        try {
            processor.processOrder("Laptop", -5);

        } catch (InsufficientStockException e) {
            System.out.println("Order failed: " + e.getMessage());

        } catch (InvalidQuantityException e) {
            System.out.println("Invalid quantity: " + e.getMessage());
        }

        System.out.println("\n===== ORDER 4 =====");

        try {
            processor.processOrder("Tablet", 2);

        } catch (InsufficientStockException | InvalidQuantityException e) {

            // Multi-catch
            System.out.println("Order error: " + e.getMessage());

            if (e.getCause() != null) {
                System.out.println("Root cause: "
                        + e.getCause().getMessage());
            }
        }

        System.out.println("\n===== ALL ORDERS PROCESSED =====");
    }
}
