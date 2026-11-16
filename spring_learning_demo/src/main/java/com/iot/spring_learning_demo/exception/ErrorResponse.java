package com.iot.spring_learning_demo.exception;

import java.time.LocalDateTime;

// Cấu trúc JSON khi phát hiện exception
public record ErrorResponse(
        LocalDateTime timestamp,

        int status,

        String error,

        String message,

        String path

) {

}
