package com.example.productservice.dto.response;

import java.math.BigDecimal;

// Dữ liệu sản phẩm trả về Client
public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stock
) {
}
