package com.iot.spring_learning_demo.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

//@NotBlank: không cho phép tên rỗng.
//@Size: giới hạn độ dài tên.
//@NotNull: bắt buộc phải có giá trị.
//@DecimalMin: giá phải từ 0.01 trở lên.
//@PositiveOrZero: số lượng không được âm.
public record ProductRequest (
        @NotBlank(message = "Product name is required")
        @Size(
                min = 2,
                max = 100,
                message = "Product name must be between 2 and 100 characters"
        )
        String name,

        @Size(max = 500,
                message = "Description cannot exceed 500 characters")
        String description,

        @NotNull(message = "Product price is required")
        @DecimalMin(
                value = "0.01",
                message = "Product price must be greater than 0"
        )
        BigDecimal price,

        @NotNull(message = "Product quantity is required")
        @PositiveOrZero(
                message = "Product quantity cannot be negative"
        )
        Integer quantity
){
}
