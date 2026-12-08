package com.example.jvlcart.seed;

import com.example.jvlcart.entity.Product;
import com.example.jvlcart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductSeeder implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            List<Product> demoProducts = List.of(
                    new Product(null, "Apple iPhone 15", 799.0, "Smartphone with A16 chip and advanced camera features", "Electronics", 4.8, "Amazon", 5,List.of("/products/1.jpg")),
                    new Product(null, "Samsung Galaxy S24", 899.0, "Premium Android smartphone with AMOLED display", "Electronics", 4.7, "Flipkart", 8,List.of("/products/2.jpg")),
                    new Product(null, "Sony WH-1000XM5", 349.99, "Wireless noise-cancelling headphones", "Electronics", 4.9, "Amazon", 12,List.of("/products/3.jpg")),
                    new Product(null, "Dell XPS 13", 999.0, "Lightweight laptop with Intel Core processor", "Laptops", 4.6, "Dell", 4,List.of("/products/4.jpg")),
                    new Product(null, "Nike Air Max", 129.99, "Comfortable running shoes for everyday use", "Footwear", 4.5, "Nike", 15,List.of("/products/5.jpg")),
                    new Product(null, "Wooden Study Table", 199.0, "Solid wood study table with storage", "Furniture", 4.4, "Amazon", 6,List.of("/products/6.jpg")),
                    new Product(null, "Logitech MX Master 3S", 99.99, "Wireless ergonomic mouse with precision tracking", "Accessories", 4.8, "Logitech", 10,List.of("/products/7.jpg")),
                    new Product(null, "Canon EOS R50", 679.0, "Mirrorless camera for photography and video recording", "Cameras", 4.7, "Canon", 3,List.of("/products/8.jpg")),
                    new Product(null, "Kindle Paperwhite", 139.99, "E-reader with a glare-free display", "Books & Readers", 4.6, "Amazon", 20,List.of("/products/9.jpg")),
                    new Product(null, "Apple AirPods Pro", 249.0, "Wireless earbuds with active noise cancellation", "Accessories", 4.8, "Apple", 7,List.of("/products/10.jpg"))
            );
            productRepository.saveAll(demoProducts);
            System.out.println("Seeded Demo Products!");
        } else {
            System.out.println("Product Already Exists!! Skipping Seed");
        }
    }
}
