
import java.io.*;
import java.util.*;

public class GenericToolkit {

    // 1. Generic Pair<K, V>
    static class Pair<K, V> {
        private K key;
        private V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        @Override
        public String toString() {
            return "(" + key + ", " + value + ")";
        }
    }


    // 2. Bounded generic class: only Number types allowed
    static class Box<T extends Number> {
        private T value;

        public Box(T value) {
            this.value = value;
        }

        public double getDoubleValue() {
            return value.doubleValue();
        }

        public T getValue() {
            return value;
        }
    }


    // 3. Generic max() method
    public static <T extends Comparable<T>> T max(
            T first, T second, T third) {

        T maximum = first;

        if (second.compareTo(maximum) > 0) {
            maximum = second;
        }

        if (third.compareTo(maximum) > 0) {
            maximum = third;
        }

        return maximum;
    }


    // 4. Wildcard: read values using ? extends Number
    public static double calculateTotal(
            List<? extends Number> numbers) {

        double total = 0;

        for (Number number : numbers) {
            total += number.doubleValue();
        }

        return total;
    }


    // Wildcard: add integers using ? super Integer
    public static void addNumbers(
            List<? super Integer> numbers) {

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
    }


    // 5. Read CSV using try-with-resources
    public static void readProducts(String fileName) {

        System.out.println("\nPRODUCTS FROM CSV:");

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {
                    System.out.println(
                            "ID: " + data[0]
                            + ", Name: " + data[1]
                            + ", Price: " + data[2]
                    );
                }
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }


    // 6. Custom AutoCloseable resource
    static class CustomResource implements AutoCloseable {

        private String resourceName;

        public CustomResource(String resourceName) {
            this.resourceName = resourceName;
            System.out.println(resourceName + " opened");
        }

        @Override
        public void close() {
            System.out.println(resourceName + " closed");
        }
    }


    public static void main(String[] args) {

        // Pair demonstration
        System.out.println("1. GENERIC PAIR");

        Pair<Integer, String> student =
                new Pair<>(101, "Priya");

        System.out.println(student);


        // Box demonstration
        System.out.println("\n2. BOUNDED GENERIC BOX");

        Box<Integer> integerBox = new Box<>(100);
        Box<Double> doubleBox = new Box<>(45.75);

        System.out.println("Integer: " + integerBox.getValue());
        System.out.println("Double: " + doubleBox.getDoubleValue());


        // max() demonstration
        System.out.println("\n3. GENERIC MAX METHOD");

        System.out.println("Maximum integer: " + max(10, 50, 30));
        System.out.println("Maximum string: " +
                max("Apple", "Mango", "Banana"));


        // Wildcard demonstration
        System.out.println("\n4. WILDCARD METHODS");

        List<Integer> numbers =
                Arrays.asList(10, 20, 30, 40);

        System.out.println(
                "Total: " + calculateTotal(numbers)
        );

        List<Number> numberList = new ArrayList<>();

        addNumbers(numberList);

        System.out.println("Added numbers: " + numberList);


        // Create sample CSV file
        System.out.println("\n5. CSV FILE HANDLING");

        String fileName = "products.csv";

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(fileName))) {

            writer.println("101,Laptop,55000");
            writer.println("102,Mouse,750");
            writer.println("103,Keyboard,1500");

        } catch (IOException e) {
            System.out.println("Unable to create CSV: " + e.getMessage());
        }

        readProducts(fileName);


        // AutoCloseable demonstration
        System.out.println("\n6. AUTOCLOSEABLE - CLOSE ORDER");

        try (CustomResource first = new CustomResource("Resource A");
             CustomResource second = new CustomResource("Resource B");
             CustomResource third = new CustomResource("Resource C")) {

            System.out.println("Inside try block");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nProgram completed.");
    }
}

