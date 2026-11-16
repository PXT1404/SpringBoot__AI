package com.iot.spring_learning_demo.dto;

import jakarta.validation.constraints.*;

public record UserRequest(
        @NotBlank
        @Size(
                min = 5,
                max = 30,
                message = "Username phải từ 5 đến 30 ký tự!"
        )
        String username,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 8, max = 100, message = "Password phải từ 8 ký tự trở lên")
        String password,

        @Min(value = 18, message = "Phải từ 18 tuổi trở lên!")
        Integer age,

        @NotBlank(message = "Phone is required")
        @Pattern(
                regexp = "^0[0-9]{9}$",
                message = "Phone must contain 10 digits and start with 0"
        )
        String phone
) {
}
