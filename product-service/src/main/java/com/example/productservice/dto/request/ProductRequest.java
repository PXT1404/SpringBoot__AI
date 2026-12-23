package com.example.productservice.dto.request;

import java.math.BigDecimal;

public record ProductRequest(
        String name,
        BigDecimal price,
        Integer quantity
) {
}