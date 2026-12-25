package com.example.productservice.controller;

import com.example.productservice.ApiResponse;
import com.example.productservice.dto.request.CreateProductRequest;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.model.Product;
import com.example.productservice.service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> findProductById(
            @NotNull(message = "Product id is required") @PathVariable Long id
    ){
        ProductResponse response = productService.findById(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Tim thay product id " + id,
                        response
                )
        );
    }
// Tạo product mới
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> create (
            @Valid @RequestBody CreateProductRequest request
            ){
        ProductResponse response = productService.create(request);
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Product created successfully",
                        response
                )
        );
    }
}
