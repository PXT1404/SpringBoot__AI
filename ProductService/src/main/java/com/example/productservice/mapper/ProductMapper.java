package com.example.productservice.mapper;

import com.example.productservice.dto.request.CreateProductRequest;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.model.Product;
import com.example.productservice.model.ProductStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ProductMapper {
    public Product toProduct (CreateProductRequest request){
        LocalDateTime now = LocalDateTime.now();
        return new Product(
                null,
                request.name(),
                request.description(),
                request.price(),
                request.quantity(),
                request.category(),
                ProductStatus.ACTIVE,
                now,
                now
        );
    }

    public ProductResponse toResponse (Product request){
        return  new ProductResponse(
                request.id(),
                request.name(),
                request.description(),
                request.price(),
                request.quantity(),
                request.category(),
                request.status()
        );
    }
}
