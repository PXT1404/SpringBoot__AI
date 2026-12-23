package com.example.productservice.dto.request;

import java.math.BigDecimal;

// PUT: gửi đầy đủ dữ liệu cần thay thế
public record UpdateProductRequest(
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        String category
) {
}
