package com.example.productservice.validation.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class PromotionCodeValidator
        implements ConstraintValidator<ValidPromotionCode, String> {

    private static final Pattern PATTERN =
            Pattern.compile("^[A-Z0-9-]+$");

    @Override
    public boolean isValid(
            String value,
            ConstraintValidatorContext context
    ) {

        // Không bắt buộc nhập mã khuyến mãi
        if (value == null || value.isBlank()) {
            return true;
        }

        // Kiểm tra định dạng mã khuyến mãi
        return PATTERN.matcher(value).matches();
    }
}