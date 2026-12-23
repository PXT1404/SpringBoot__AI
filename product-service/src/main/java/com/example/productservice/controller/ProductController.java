package com.example.productservice.controller;


import com.example.productservice.ApiResponse;
import com.example.productservice.domain.ProductStatus;
import com.example.productservice.dto.request.CreateProductRequest;
import com.example.productservice.dto.request.PatchProductRequest;
import com.example.productservice.dto.request.UpdateProductRequest;
import com.example.productservice.dto.response.PageResponse;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {

        this.productService = productService;
    }

    // 1. Tạo sản phẩm
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> create(
            @RequestBody CreateProductRequest request
    ) {

        ProductResponse response = productService.create(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(ApiResponse.success(
                        "Product created successfully",
                        response
                ));
    }

    // 2. Lấy danh sách sản phẩm
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> findAll() {

        List<ProductResponse> response = productService.findAll();

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Get products successfully",
                        response
                )
        );
    }

    // 3. Lấy chi tiết sản phẩm
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> findById(
            @PathVariable Long id
    ) {

        ProductResponse response = productService.findById(id);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Get product successfully",
                        response
                )
        );
    }

    // 4. Cập nhật toàn bộ sản phẩm
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> update(
            @PathVariable Long id,
            @RequestBody UpdateProductRequest request
    ) {

        ProductResponse response = productService.update(id, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Update product successfully",
                        response
                )
        );
    }

    // 5. Cập nhật một phần sản phẩm
    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> patch(
            @PathVariable Long id,
            @RequestBody PatchProductRequest request
    ) {

        ProductResponse response = productService.patch(id, request);

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Patch product successfully",
                        response
                )
        );
    }

    // 6. Xóa sản phẩm
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        productService.delete(id);

        return ResponseEntity.noContent().build();
    }

    // 7. Tìm kiếm
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> getProducts(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size,

            @RequestParam(required = false)
            String keyword,

            @RequestParam(required = false)
            String category,

            @RequestParam(required = false)
            ProductStatus status

    ) {

        PageResponse<ProductResponse> response =
                productService.getProducts(
                        page,
                        size,
                        keyword,
                        category,
                        status
                );

        return ResponseEntity.ok(
                ApiResponse.success(
                        "Products retrieved successfully",
                        response
                )
        );
    }
}