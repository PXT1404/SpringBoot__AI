package com.example.productservice;

import com.example.productservice.domain.Product;
import com.example.productservice.domain.ProductStatus;
import com.example.productservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class ProductDataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public ProductDataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {

        List<Product> products = List.of(

                // SMARTPHONE
                create("iPhone 17", "Apple smartphone", 25000000, 10, "SMARTPHONE", ProductStatus.ACTIVE),
                create("iPhone 17 Pro", "Apple premium smartphone", 35000000, 5, "SMARTPHONE", ProductStatus.ACTIVE),
                create("iPhone 16", "Apple smartphone", 20000000, 8, "SMARTPHONE", ProductStatus.ACTIVE),
                create("Samsung Galaxy S26", "Samsung flagship", 28000000, 12, "SMARTPHONE", ProductStatus.ACTIVE),
                create("Samsung Galaxy A56", "Samsung mid-range", 10000000, 20, "SMARTPHONE", ProductStatus.ACTIVE),
                create("Xiaomi 15", "Xiaomi flagship", 18000000, 0, "SMARTPHONE", ProductStatus.OUT_OF_STOCK),
                create("Xiaomi Redmi Note 14", "Xiaomi budget phone", 6000000, 15, "SMARTPHONE", ProductStatus.ACTIVE),
                create("OPPO Reno 14", "OPPO smartphone", 12000000, 7, "SMARTPHONE", ProductStatus.ACTIVE),
                create("Vivo V50", "Vivo smartphone", 11000000, 0, "SMARTPHONE", ProductStatus.OUT_OF_STOCK),
                create("Google Pixel 10", "Google smartphone", 22000000, 4, "SMARTPHONE", ProductStatus.INACTIVE),

                // LAPTOP
                create("MacBook Pro M4", "Apple professional laptop", 45000000, 6, "LAPTOP", ProductStatus.ACTIVE),
                create("MacBook Air M4", "Apple lightweight laptop", 30000000, 10, "LAPTOP", ProductStatus.ACTIVE),
                create("Dell XPS 15", "Dell premium laptop", 38000000, 3, "LAPTOP", ProductStatus.ACTIVE),
                create("Dell Inspiron 15", "Dell office laptop", 16000000, 12, "LAPTOP", ProductStatus.ACTIVE),
                create("ASUS ROG Strix", "Gaming laptop", 42000000, 0, "LAPTOP", ProductStatus.OUT_OF_STOCK),
                create("ASUS Vivobook 15", "ASUS office laptop", 15000000, 8, "LAPTOP", ProductStatus.ACTIVE),
                create("Lenovo ThinkPad X1", "Business laptop", 35000000, 5, "LAPTOP", ProductStatus.INACTIVE),
                create("HP Pavilion 15", "HP office laptop", 17000000, 9, "LAPTOP", ProductStatus.ACTIVE),

                // TABLET
                create("iPad Pro M4", "Apple professional tablet", 30000000, 5, "TABLET", ProductStatus.ACTIVE),
                create("iPad Air M3", "Apple tablet", 18000000, 10, "TABLET", ProductStatus.ACTIVE),
                create("Samsung Galaxy Tab S10", "Samsung tablet", 22000000, 0, "TABLET", ProductStatus.OUT_OF_STOCK),
                create("Xiaomi Pad 7", "Xiaomi tablet", 9000000, 15, "TABLET", ProductStatus.ACTIVE),

                // ACCESSORY
                create("AirPods Pro 2", "Apple wireless earbuds", 6000000, 20, "ACCESSORY", ProductStatus.ACTIVE),
                create("AirPods 4", "Apple wireless earbuds", 4000000, 15, "ACCESSORY", ProductStatus.ACTIVE),
                create("Sony WH-1000XM6", "Sony wireless headphone", 9000000, 7, "ACCESSORY", ProductStatus.ACTIVE),
                create("Logitech MX Master 3S", "Wireless mouse", 2500000, 0, "ACCESSORY", ProductStatus.OUT_OF_STOCK),
                create("Keychron K8", "Mechanical keyboard", 2200000, 12, "ACCESSORY", ProductStatus.ACTIVE),

                // MONITOR
                create("LG UltraGear 27", "Gaming monitor", 8000000, 8, "MONITOR", ProductStatus.ACTIVE),
                create("Samsung Odyssey G7", "Gaming monitor", 12000000, 4, "MONITOR", ProductStatus.ACTIVE),
                create("Dell UltraSharp 27", "Professional monitor", 11000000, 0, "MONITOR", ProductStatus.OUT_OF_STOCK)
        );

        products.forEach(productRepository::save);
    }

    private Product create(
            String name,
            String description,
            double price,
            int quantity,
            String category,
            ProductStatus status
    ) {
        LocalDateTime now = LocalDateTime.now();

        return new Product(
                null,
                name,
                description,
                BigDecimal.valueOf(price),
                quantity,
                category,
                status,
                now,
                now
        );
    }
}