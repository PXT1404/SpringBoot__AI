package com.example.productservice.mapper;

import com.example.productservice.domain.Product;
import com.example.productservice.domain.ProductStatus;
import com.example.productservice.dto.request.CreateProductRequest;
import com.example.productservice.dto.request.PatchProductRequest;
import com.example.productservice.dto.request.UpdateProductRequest;
import com.example.productservice.dto.response.ProductResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class ProductMapper {

    // Chuyển CreateProductRequest thành Product
    public Product toProduct(CreateProductRequest request) {

        return new Product(
                null,
                request.name(),
                request.description(),
                request.price(),
                request.quantity(),
                request.category(),
                ProductStatus.ACTIVE,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    // Chuyển UpdateProductRequest thành Product
    public Product toProduct(
            Long id,
            UpdateProductRequest request
    ) {

        return new Product(
                id,
                request.name(),
                request.description(),
                request.price(),
                request.quantity(),
                request.category(),
                ProductStatus.ACTIVE,
                LocalDateTime.now(),
                LocalDateTime.now()


        );
    }

    // Chuyển Product thành ProductResponse
    public ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.id(),
                product.name(),
                product.description(),
                product.price(),
                product.quantity(),
                product.category(),
                product.status()
        );
    }

    // Cập nhật một phần thông tin Product
    public Product applyPatch(
            Product current,
            PatchProductRequest request
    ) {

        String name = request.name() != null
                ? request.name()
                : current.name();

        BigDecimal price = request.price() != null
                ? request.price()
                : current.price();

        Integer quantity = request.quantity() != null
                ? request.quantity()
                : current.quantity();

        return new Product(
                current.id(),
                current.name(),
                current.description(),
                current.price(),
                current.quantity(),
                current.category(),
                current.status(),
                current.createdAt(),
                LocalDateTime.now()
        );
    }
}