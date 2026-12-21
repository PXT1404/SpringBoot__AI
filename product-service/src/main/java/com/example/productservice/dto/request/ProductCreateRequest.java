package com.example.productservice.dto.request;

import java.math.BigDecimal;

// Dữ liệu Client gửi lên để tạo sản phẩm
public record ProductCreateRequest(
        String name,
        String description,
        BigDecimal price,
        Integer stock
) {
}