package com.example.productservice.dto.response;

import com.example.productservice.model.ProductStatus;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        String category,
        ProductStatus status
) {
}
