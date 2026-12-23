package com.example.productservice.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

// record tự sinh constructor, getter, setter, ...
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

//- Sản phẩm mới được tạo mặc định có trạng thái ACTIVE nếu số lượng lớn hơn 0.
//- Nếu số lượng bằng 0, trạng thái là OUT_OF_STOCK.
//- Sản phẩm INACTIVE không được hiển thị trong API danh sách dành cho khách hàng.
//- Giá sản phẩm phải lớn hơn 0.
//- Số lượng tồn kho không được âm.