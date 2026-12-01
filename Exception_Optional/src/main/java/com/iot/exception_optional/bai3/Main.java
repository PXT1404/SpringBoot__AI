package com.iot.exception_optional.bai3;

import com.iot.exception_optional.Product;
import com.iot.exception_optional.exception.ProductNotFoundException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class Main {
    public static List<Product> sampleProducts() {
        return List.of(
                new Product(1L, "ESP32-D0WD-V3 Module", new BigDecimal("120000"), 15),
                new Product(2L, "STM32F103C8T6 Board", new BigDecimal("95000"), 0),
                new Product(3L, "LEFOO RS485 Temp Sensor", new BigDecimal("450000"), 8),
                new Product(4L, "HANNA HI8711 pH Controller", new BigDecimal("3200000"), 0),
                new Product(5L, "MeanWell 24V 5A Power Supply", new BigDecimal("380000"), 20)
        );
    }
    public static void main(String[] args) {
        ProductService productService = new ProductService(sampleProducts());
        productService.findById(1L)
                .ifPresent(product -> System.out.println(product.getName()));

        String nameWithOrElse = productService.findById(999L)
                .map(Product::getName)
                .orElse("Default Product");
        System.out.println("orElse result (id=999): " + nameWithOrElse);

        Product defaultProduct = productService.findById(9999L)
                .orElseGet((() ->  new Product(0L, "DEFAULT", new BigDecimal("0"), 0)));
        System.out.println("orElseGet result (id=9999): " + defaultProduct);

        try{
            Product nullProduct = productService.findById(99999L)
                    .orElseThrow(() -> new ProductNotFoundException("Product id 9999L not found"));
            System.out.println("orElseThrow result (id=99999): " + nullProduct);
        } catch (ProductNotFoundException e){
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        Optional<String> productName = productService.findById(2L)
                .map(Product::getName);

        System.out.println("Map result (id = 2): " + productName.orElse("N/A"));

        Optional<Product> inStock1 = productService.findById(3L)
                .filter(product -> product.getStock() > 0);

        System.out.println("filter in-stock (id=3) present: " + inStock1.isPresent());

        Optional<Product> inStock2 = productService.findById(4L)
                .filter(product -> product.getStock() > 0);

        System.out.println("filter in-stock (id=4) present: " + inStock2.isPresent());

    }
}
