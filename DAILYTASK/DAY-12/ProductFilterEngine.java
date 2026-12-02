
import java.util.*;
import java.util.function.*;

public class ProductFilterEngine {

    // Product model
    static class Product {

        private int id;
        private String name;
        private String category;
        private double price;
        private boolean inStock;

        public Product(int id, String name, String category,
                       double price, boolean inStock) {

            this.id = id;
            this.name = name;
            this.category = category;
            this.price = price;
            this.inStock = inStock;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getCategory() {
            return category;
        }

        public double getPrice() {
            return price;
        }

        public boolean isInStock() {
            return inStock;
        }

        @Override
        public String toString() {
            return "ID: " + id
                    + ", Name: " + name
                    + ", Category: " + category
                    + ", Price: " + price
                    + ", In Stock: " + inStock;
        }
    }


    public static void main(String[] args) {

        // Product catalogue
        List<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", "Electronics", 55000, true));
        products.add(new Product(102, "Mouse", "Electronics", 750, true));
        products.add(new Product(103, "Keyboard", "Electronics", 1500, false));
        products.add(new Product(104, "Chair", "Furniture", 4500, true));
        products.add(new Product(105, "Table", "Furniture", 8000, false));
        products.add(new Product(106, "Headphones", "Electronics", 2500, true));
        products.add(new Product(107, "Notebook", "Stationery", 100, true));

        System.out.println("1. ALL PRODUCTS");

        products.forEach(System.out::println);


        // 1. Predicate - Price filter
        Predicate<Product> priceFilter =
                product -> product.getPrice() <= 5000;


        // 2. Predicate - Category filter
        Predicate<Product> categoryFilter =
                product -> product.getCategory()
                        .equalsIgnoreCase("Electronics");


        // 3. Predicate - In-stock filter
        Predicate<Product> stockFilter =
                Product::isInStock;


        // 4. Compose predicates
        Predicate<Product> combinedFilter =
                priceFilter.and(categoryFilter).and(stockFilter);

        System.out.println("\n2. FILTERED PRODUCTS");

        products.stream()
                .filter(combinedFilter)
                .forEach(System.out::println);


        // Predicate OR example
        Predicate<Product> furnitureOrStationery =
                product -> product.getCategory().equals("Furniture")
                        || product.getCategory().equals("Stationery");

        System.out.println("\n3. FURNITURE OR STATIONERY");

        products.stream()
                .filter(furnitureOrStationery)
                .forEach(System.out::println);


        // Predicate negate example
        System.out.println("\n4. OUT OF STOCK PRODUCTS");

        products.stream()
                .filter(stockFilter.negate())
                .forEach(System.out::println);


        // 5. Function - Transform product into product name
        Function<Product, String> getName =
                Product::getName;


        // Function - Transform price into discounted price
        Function<Product, Double> applyDiscount =
                product -> product.getPrice() * 0.90;


        // Function chaining using andThen()
        Function<Product, String> productDetails =
                applyDiscount.andThen(
                        price -> "Discounted Price: " + price
                );

        System.out.println("\n5. FUNCTION TRANSFORMATION");

        products.stream()
                .map(getName)
                .forEach(System.out::println);

        System.out.println("\nDISCOUNTED PRICES");

        products.stream()
                .map(product -> product.getName()
                        + " -> "
                        + productDetails.apply(product))
                .forEach(System.out::println);


        // 6. Consumer - Print product
        Consumer<Product> printProduct =
                System.out::println;

        System.out.println("\n6. CONSUMER");

        products.forEach(printProduct);


        // 7. Supplier - Create default products
        Supplier<Product> defaultProduct =
                () -> new Product(
                        108,
                        "USB Cable",
                        "Electronics",
                        300,
                        true
                );

        Product newProduct = defaultProduct.get();

        System.out.println("\n7. SUPPLIER DEFAULT PRODUCT");

        System.out.println(newProduct);


        // Add default product to catalogue
        products.add(defaultProduct.get());

        System.out.println("\nFINAL PRODUCT COUNT: " + products.size());


        // 8. Method reference examples
        System.out.println("\n8. METHOD REFERENCES");

        // Lambda: product -> product.getName()
        // Method reference: Product::getName

        // Lambda: product -> System.out.println(product)
        // Method reference: System.out::println

        // Lambda: product -> product.isInStock()
        // Method reference: Product::isInStock

        // Lambda: () -> new Product(...)
        // Supplier lambda needs constructor arguments,
        // so it cannot directly become Product::new here.

        System.out.println("Suitable lambdas replaced with method references.");
    }
}
