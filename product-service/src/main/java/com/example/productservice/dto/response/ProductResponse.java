package com.example.productservice.dto.response;

import com.example.productservice.domain.ProductStatus;

import java.math.BigDecimal;

// Dữ liệu sản phẩm trả về Client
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
