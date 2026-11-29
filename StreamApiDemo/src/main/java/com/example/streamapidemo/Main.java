package com.example.streamapidemo;

import com.example.streamapidemo.dto.Product;
import com.example.streamapidemo.service.ProductService;

import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Product> products = List.of(

                new Product(
                        1L,
                        "Laptop Dell",
                        "Electronics",
                        new BigDecimal("20000000"),
                        10
                ),

                new Product(
                        2L,
                        "Mouse Logitech",
                        "Electronics",
                        new BigDecimal("500000"),
                        50
                ),

                new Product(
                        3L,
                        "Keyboard",
                        "Electronics",
                        new BigDecimal("1000000"),
                        0
                ),

                new Product(
                        4L,
                        "T-Shirt",
                        "Fashion",
                        new BigDecimal("200000"),
                        100
                ),

                new Product(
                        5L,
                        "Java Book",
                        "Books",
                        new BigDecimal("300000"),
                        20
                )
        );

        ProductService productService = new ProductService(products);

        // 1. Lấy tất cả sản phẩm
        System.out.println("ALL PRODUCTS");

        productService.findAll().forEach(System.out::println);

        // 2. Lấy sản phẩm còn hàng
        System.out.println("\nAVAILABLE PRODUCTS");

        productService.findAvailableProducts()
                .forEach(System.out::println);

        // 3. Tìm sản phẩm theo ID
        System.out.println("\nFIND PRODUCT");

        productService.findById(1L)
                .ifPresent(System.out::println);

        // 4. Lấy tên sản phẩm
        System.out.println("\nPRODUCT NAMES");

        productService.getProductNames()
                .forEach(System.out::println);

        // 5. Thống kê theo danh mục
        System.out.println("\nPRODUCT COUNT BY CATEGORY");

        System.out.println(productService.countByCategory());

        // 6. Tính giá trị tồn kho
        System.out.println("\nINVENTORY VALUE");

        System.out.println(
                productService.calculateInventoryValue()
        );
    }
}
