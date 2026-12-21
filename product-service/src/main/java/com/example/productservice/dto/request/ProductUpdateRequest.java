package com.example.productservice.dto.request;

import java.math.BigDecimal;

// PUT: gửi đầy đủ dữ liệu cần thay thế
public record ProductUpdateRequest(
        String name,
        String description,
        BigDecimal price,
        Integer stock
) {
}
