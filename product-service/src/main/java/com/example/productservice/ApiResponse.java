package com.example.productservice;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public record ApiResponse<T>(
        boolean success,
        String message,
        T data,
        LocalDateTime timestamp
) {

    public static <T> ApiResponse<T> success(
            String message,
            T data
    ) {

        return new ApiResponse<>(
                true,
                message,
                data,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(String message, Map<String, List<String>> errors) {

        return new ApiResponse<>(
                false,
                message,
                null,
                LocalDateTime.now()
        );
    }
}
