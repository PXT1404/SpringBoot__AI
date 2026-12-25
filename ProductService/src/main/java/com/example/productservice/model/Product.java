package com.example.productservice.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Product(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        String category,
        ProductStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {
}

