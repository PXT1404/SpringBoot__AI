package com.example.streamapidemo.bai5;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static com.example.streamapidemo.bai5.Order.Status.*;

public class OrderData {

    public static List<Order> getSampleOrders() {
        return List.of(
                // --- Tháng 08/2026 (5 đơn) ---
                new Order(1L, 101L, new BigDecimal("25000000"), LocalDateTime.of(2026, 8, 5, 9, 30), COMPLETED),
                new Order(2L, 102L, new BigDecimal("1850000"), LocalDateTime.of(2026, 8, 12, 14, 15), COMPLETED),
                new Order(3L, 103L, new BigDecimal("450000"), LocalDateTime.of(2026, 8, 18, 20, 0), CANCELLED),
                new Order(4L, 101L, new BigDecimal("2200000"), LocalDateTime.of(2026, 8, 22, 11, 45), COMPLETED),
                new Order(5L, 104L, new BigDecimal("3400000"), LocalDateTime.of(2026, 8, 29, 16, 20), COMPLETED),

                // --- Tháng 09/2026 (7 đơn) ---
                new Order(6L, 105L, new BigDecimal("28500000"), LocalDateTime.of(2026, 9, 2, 10, 10), COMPLETED),
                new Order(7L, 102L, new BigDecimal("1200000"), LocalDateTime.of(2026, 9, 7, 8, 50), CANCELLED),
                new Order(8L, 101L, new BigDecimal("9500000"), LocalDateTime.of(2026, 9, 14, 15, 30), COMPLETED),
                new Order(9L, 106L, new BigDecimal("700000"), LocalDateTime.of(2026, 9, 19, 19, 5), COMPLETED),
                new Order(10L, 103L, new BigDecimal("5200000"), LocalDateTime.of(2026, 9, 21, 13, 40), COMPLETED),
                new Order(11L, 107L, new BigDecimal("1600000"), LocalDateTime.of(2026, 9, 25, 17, 0), COMPLETED),
                new Order(12L, 104L, new BigDecimal("2700000"), LocalDateTime.of(2026, 9, 30, 21, 15), CANCELLED),

                // --- Tháng 10/2026 (9 đơn) ---
                new Order(13L, 101L, new BigDecimal("4500000"), LocalDateTime.of(2026, 10, 3, 9, 0), COMPLETED),
                new Order(14L, 105L, new BigDecimal("1950000"), LocalDateTime.of(2026, 10, 6, 11, 20), COMPLETED),
                new Order(15L, 102L, new BigDecimal("12000000"), LocalDateTime.of(2026, 10, 10, 14, 55), COMPLETED),
                new Order(16L, 106L, new BigDecimal("350000"), LocalDateTime.of(2026, 10, 13, 8, 30), COMPLETED),
                new Order(17L, 103L, new BigDecimal("8900000"), LocalDateTime.of(2026, 10, 17, 16, 45), COMPLETED),
                new Order(18L, 107L, new BigDecimal("650000"), LocalDateTime.of(2026, 10, 20, 12, 10), CANCELLED),
                new Order(19L, 101L, new BigDecimal("15500000"), LocalDateTime.of(2026, 10, 24, 18, 25), COMPLETED),
                new Order(20L, 104L, new BigDecimal("4100000"), LocalDateTime.of(2026, 10, 27, 10, 40), COMPLETED),
                new Order(21L, 105L, new BigDecimal("2300000"), LocalDateTime.of(2026, 10, 31, 22, 0), COMPLETED),

                // --- Tháng 11/2026 (9 đơn - tháng hiện tại) ---
                new Order(22L, 102L, new BigDecimal("6800000"), LocalDateTime.of(2026, 11, 4, 9, 15), COMPLETED),
                new Order(23L, 101L, new BigDecimal("3200000"), LocalDateTime.of(2026, 11, 9, 15, 10), COMPLETED),
                new Order(24L, 106L, new BigDecimal("1450000"), LocalDateTime.of(2026, 11, 14, 11, 50), CANCELLED),
                new Order(25L, 103L, new BigDecimal("19000000"), LocalDateTime.of(2026, 11, 20, 14, 30), SHIPPING),
                new Order(26L, 107L, new BigDecimal("2900000"), LocalDateTime.of(2026, 11, 24, 17, 45), COMPLETED),
                new Order(27L, 105L, new BigDecimal("7400000"), LocalDateTime.of(2026, 11, 27, 10, 5), SHIPPING),
                new Order(28L, 104L, new BigDecimal("5600000"), LocalDateTime.of(2026, 11, 29, 19, 30), CONFIRMED),
                new Order(29L, 101L, new BigDecimal("11200000"), LocalDateTime.of(2026, 11, 30, 8, 45), CONFIRMED),
                new Order(30L, 102L, new BigDecimal("980000"), LocalDateTime.of(2026, 11, 30, 13, 20), PENDING)
        );
    }
}