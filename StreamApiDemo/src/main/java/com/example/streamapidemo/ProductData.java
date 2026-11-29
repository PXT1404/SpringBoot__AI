package com.example.streamapidemo;

import com.example.streamapidemo.dto.Product;

import java.math.BigDecimal;
import java.util.List;

public class ProductData {
    public static List<Product> getSampleProducts() {
        return List.of(
                // 1. Electronics (5 sản phẩm)
                new Product(1L, "Laptop Dell XPS 13", "Electronics", new BigDecimal("25000000"), 12),
                new Product(2L, "Laptop Gaming Asus ROG", "Electronics", new BigDecimal("28500000"), 5),
                new Product(3L, "Tai nghe Sony WH-1000XM5", "Electronics", new BigDecimal("6500000"), 25),
                new Product(4L, "Chuột không dây Logitech MX Master 3S", "Electronics", new BigDecimal("2200000"), 35),
                new Product(5L, "Bàn phím cơ Keychron K2", "Electronics", new BigDecimal("1850000"), 0), // Hết hàng

                // 2. Fashion (4 sản phẩm)
                new Product(6L, "Áo khoác gió Uniqlo", "Fashion", new BigDecimal("1200000"), 40),
                new Product(7L, "Giày chạy bộ Nike Air Zoom", "Fashion", new BigDecimal("3400000"), 18),
                new Product(8L, "Quần Jeans Levi's 501", "Fashion", new BigDecimal("1950000"), 22),
                new Product(9L, "Balo chống nước Samsonite", "Fashion", new BigDecimal("2700000"), 0), // Hết hàng

                // 3. Books (3 sản phẩm)
                new Product(10L, "Sách Clean Code", "Books", new BigDecimal("450000"), 50),
                new Product(11L, "Sách Effective Java", "Books", new BigDecimal("520000"), 30),
                new Product(12L, "Bộ sách Harry Potter trọn bộ", "Books", new BigDecimal("1600000"), 10),

                // 4. Food (3 sản phẩm)
                new Product(13L, "Cà phê hạt Arabica Cầu Đất 1kg", "Food", new BigDecimal("350000"), 60),
                new Product(14L, "Hộp quà Yến sào cao cấp", "Food", new BigDecimal("4200000"), 8),
                new Product(15L, "Mật ong rừng nguyên chất 1L", "Food", new BigDecimal("650000"), 28)
        );
    }
}