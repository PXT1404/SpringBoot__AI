package com.iot.productmanagement;

import com.iot.productmanagement.dto.Product;
import com.iot.productmanagement.exception.InsufficientStockException;
import com.iot.productmanagement.exception.ProductNotFoundException;
import com.iot.productmanagement.service.ProductService;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        ProductService productService = new ProductService();

        // Tạo sản phẩm
        productService.createProduct(
                new Product(
                        1L,
                        "Laptop",
                        new BigDecimal("20000000"),
                        10
                )
        );

        productService.createProduct(
                new Product(
                        2L,
                        "Mouse",
                        new BigDecimal("500000"),
                        20
                )
        );

        // Tìm sản phẩm
        try {

            Product product = productService.findById(1L);

            System.out.println("Found: " + product.getName());

        } catch (ProductNotFoundException e) {

            System.out.println(e.getMessage());
        }

        // Mua sản phẩm
        try {

            productService.purchaseProduct(1L, 5);

            System.out.println("Purchase successfully");

        } catch (ProductNotFoundException |
                 InsufficientStockException e) {

            System.out.println("Purchase failed: " + e.getMessage());
        }

        // Mua số lượng vượt tồn kho
        try {

            productService.purchaseProduct(1L, 100);

        } catch (InsufficientStockException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // Tìm sản phẩm không tồn tại
        try {

            productService.findById(100L);

        } catch (ProductNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
