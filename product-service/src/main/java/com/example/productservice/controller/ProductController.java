
package com.example.productservice.controller;

import com.example.productservice.dto.request.*;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.service.ProductService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    // Constructor Injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET: Lấy danh sách sản phẩm
    @GetMapping
    public ResponseEntity<List<ProductResponse>> findAll() {

        return ResponseEntity.ok(
                productService.findAll()
        );
    }

    // GET: Tìm sản phẩm theo tên
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> findByName(
            @RequestParam String name
    ) {
        return ResponseEntity.ok(
                productService.findByName(name)
        );
    }


    // GET: Lấy chi tiết sản phẩm
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                productService.findById(id)
        );
    }

    // POST: Tạo sản phẩm mới
    @PostMapping
    public ResponseEntity<ProductResponse> create(
            @RequestBody ProductCreateRequest request
    ) {

        ProductResponse product =
                productService.create(request);

        URI location = URI.create(
                "/api/v1/products/" + product.id()
        );

        return ResponseEntity
                .created(location)
                .body(product);
    }

    // PUT: Cập nhật toàn bộ thông tin
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> update(
            @PathVariable Long id,
            @RequestBody ProductUpdateRequest request
    ) {

        return ResponseEntity.ok(
                productService.update(id, request)
        );
    }

    // PATCH: Cập nhật một phần thông tin
    @PatchMapping("/{id}")
    public ResponseEntity<ProductResponse> patch(
            @PathVariable Long id,
            @RequestBody ProductPatchRequest request
    ) {

        return ResponseEntity.ok(
                productService.patch(id, request)
        );
    }

    // DELETE: Xóa sản phẩm
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {

        productService.delete(id);

        return ResponseEntity.noContent().build();
    }
}
