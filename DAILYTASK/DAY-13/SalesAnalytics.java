
import java.util.*;
import java.util.stream.*;
import java.util.concurrent.ThreadLocalRandom;

public class SalesAnalytics {

    // Order model
    static class Order {

        private int orderId;
        private String customer;
        private String category;
        private String status;
        private List<String> products;
        private double totalAmount;

        public Order(int orderId, String customer, String category,
                     String status, List<String> products,
                     double totalAmount) {

            this.orderId = orderId;
            this.customer = customer;
            this.category = category;
            this.status = status;
            this.products = products;
            this.totalAmount = totalAmount;
        }

        public String getCustomer() {
            return customer;
        }

        public String getCategory() {
            return category;
        }

        public String getStatus() {
            return status;
        }

        public List<String> getProducts() {
            return products;
        }

        public double getTotalAmount() {
            return totalAmount;
        }

        @Override
        public String toString() {
            return "Order ID: " + orderId
                    + ", Customer: " + customer
                    + ", Category: " + category
                    + ", Status: " + status
                    + ", Products: " + products
                    + ", Amount: " + totalAmount;
        }
    }


    // Generate 1000 sample orders
    public static List<Order> generateOrders() {

        List<Order> orders = new ArrayList<>();

        String[] customers = {
                "Arun", "Priya", "Kavin", "Divya", "Rahul",
                "Meena", "Sanjay", "Nithya", "Vijay", "Anu"
        };

        String[] categories = {
                "Electronics", "Clothing", "Furniture", "Books"
        };

        String[] statuses = {
                "COMPLETED", "PENDING", "CANCELLED"
        };

        String[] productNames = {
                "Laptop", "Mouse", "Shirt", "Jeans",
                "Chair", "Table", "Java Book", "Notebook"
        };

        Random random = new Random(42);

        for (int i = 1; i <= 1000; i++) {

            String customer =
                    customers[random.nextInt(customers.length)];

            String category =
                    categories[random.nextInt(categories.length)];

            String status =
                    statuses[random.nextInt(statuses.length)];

            int productCount = random.nextInt(4) + 1;

            List<String> products = new ArrayList<>();

            for (int j = 0; j < productCount; j++) {
                products.add(
                        productNames[random.nextInt(productNames.length)]
                );
            }

            double amount = 500 + random.nextInt(9500);

            orders.add(new Order(
                    i,
                    customer,
                    category,
                    status,
                    products,
                    amount
            ));
        }

        return orders;
    }


    public static void main(String[] args) {

        List<Order> orders = generateOrders();

        System.out.println("TOTAL ORDERS: " + orders.size());


        // 1. Revenue by category
        System.out.println("\n1. REVENUE BY CATEGORY");

        Map<String, Double> revenueByCategory =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getCategory,
                                TreeMap::new,
                                Collectors.summingDouble(
                                        Order::getTotalAmount
                                )
                        ));

        revenueByCategory.forEach((category, revenue) ->
                System.out.printf(
                        "%s : Rs. %.2f%n",
                        category, revenue
                )
        );


        // 2. Top 3 customers by total spending
        System.out.println("\n2. TOP 3 CUSTOMERS");

        Map<String, Double> customerSpending =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(
                                        Order::getTotalAmount
                                )
                        ));

        customerSpending.entrySet()
                .stream()
                .sorted(
                        Map.Entry.<String, Double>comparingByValue()
                                .reversed()
                                .thenComparing(Map.Entry::getKey)
                )
                .limit(3)
                .forEach(entry ->
                        System.out.printf(
                                "%s : Rs. %.2f%n",
                                entry.getKey(),
                                entry.getValue()
                        )
                );


        // 3. Partition orders by status
        System.out.println("\n3. ORDER PARTITION");

        Map<Boolean, List<Order>> partitionedOrders =
                orders.stream()
                        .collect(Collectors.partitioningBy(
                                order -> order.getStatus()
                                        .equals("COMPLETED")
                        ));

        System.out.println(
                "Completed orders: "
                        + partitionedOrders.get(true).size()
        );

        System.out.println(
                "Non-completed orders: "
                        + partitionedOrders.get(false).size()
        );


        // 4. Average basket size
        System.out.println("\n4. AVERAGE BASKET SIZE");

        double averageBasketSize =
                orders.stream()
                        .mapToInt(order -> order.getProducts().size())
                        .average()
                        .orElse(0.0);

        System.out.printf(
                "Average products per order: %.2f%n",
                averageBasketSize
        );


        // 5. Comma-joined product list
        System.out.println("\n5. UNIQUE PRODUCT LIST");

        String productList =
                orders.stream()
                        .flatMap(order -> order.getProducts().stream())
                        .distinct()
                        .sorted()
                        .collect(Collectors.joining(", "));

        System.out.println(productList);


        // 6. Sequential vs Parallel CPU-heavy processing
        System.out.println("\n6. SEQUENTIAL VS PARALLEL PROCESSING");

        // Warm-up both approaches
        orders.stream()
                .mapToDouble(order -> cpuHeavy(order.getProducts().size()))
                .sum();

        orders.parallelStream()
                .mapToDouble(order -> cpuHeavy(order.getProducts().size()))
                .sum();


        // Sequential processing
        long start = System.nanoTime();

        double sequentialResult =
                orders.stream()
                        .mapToDouble(order ->
                                cpuHeavy(order.getProducts().size()))
                        .sum();

        long sequentialTime = System.nanoTime() - start;


        // Parallel processing
        start = System.nanoTime();

        double parallelResult =
                orders.parallelStream()
                        .mapToDouble(order ->
                                cpuHeavy(order.getProducts().size()))
                        .sum();

        long parallelTime = System.nanoTime() - start;


        System.out.println(
                "Sequential result: " + sequentialResult
        );

        System.out.println(
                "Parallel result: " + parallelResult
        );

        System.out.println(
                "Sequential time: " + sequentialTime + " ns"
        );

        System.out.println(
                "Parallel time: " + parallelTime + " ns"
        );

        System.out.println("\nSALES ANALYTICS COMPLETED!");
    }


    // Simulate CPU-intensive calculation
    public static double cpuHeavy(int input) {

        double result = 0;

        for (int i = 1; i <= 5000; i++) {

            result += Math.sqrt(i * input + 1)
                    * Math.sin(i);
        }

        return result;
    }
}
