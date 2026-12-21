package com.example.productservice.service;

import com.example.productservice.dto.request.*;
import com.example.productservice.dto.response.ProductResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    // Giả lập Database bằng ConcurrentHashMap
    private final Map<Long, ProductResponse> products =
            new ConcurrentHashMap<>();

    // Tự động tạo ID
    private final AtomicLong sequence = new AtomicLong(0);

    // Tìm sản phầm theo tên ( Tìm đúng chính xác)
    public List<ProductResponse> findByName(String name){
        if( name == null || name.isBlank()) return Collections.emptyList();

        String keyword = name.trim().toLowerCase();

        List<ProductResponse> responseList = products.values().stream()
                .filter(productResponse -> productResponse.name().toLowerCase().contains(keyword))
                .toList();

        if (responseList.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found by " + name
            );
        }

        return responseList;
    }

    // Lấy tất cả sản phẩm
    public List<ProductResponse> findAll() {

        return products.values()
                .stream()
                .sorted(Comparator.comparing(ProductResponse::id))
                .toList();
    }

    // Tìm sản phẩm theo ID
    public ProductResponse findById(Long id) {

        ProductResponse product = products.get(id);

        if (product == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            );
        }

        return product;
    }

    // Tạo sản phẩm
    public ProductResponse create(ProductCreateRequest request) {

        Long id = sequence.incrementAndGet();

        ProductResponse product = new ProductResponse(
                id,
                request.name(),
                request.description(),
                request.price(),
                request.stock()
        );

        products.put(id, product);

        return product;
    }

    // PUT: Thay thế thông tin sản phẩm
    public ProductResponse update(
            Long id,
            ProductUpdateRequest request
    ) {

        findById(id);

        ProductResponse updatedProduct = new ProductResponse(
                id,
                request.name(),
                request.description(),
                request.price(),
                request.stock()
        );

        products.put(id, updatedProduct);

        return updatedProduct;
    }

    // PATCH: Cập nhật một phần thông tin
    public ProductResponse patch(
            Long id,
            ProductPatchRequest request
    ) {

        ProductResponse oldProduct = findById(id);

        ProductResponse updatedProduct = new ProductResponse(
                id,
                request.name() != null
                        ? request.name()
                        : oldProduct.name(),

                request.description() != null
                        ? request.description()
                        : oldProduct.description(),

                request.price() != null
                        ? request.price()
                        : oldProduct.price(),

                request.stock() != null
                        ? request.stock()
                        : oldProduct.stock()
        );

        products.put(id, updatedProduct);

        return updatedProduct;
    }

    // Xóa sản phẩm
    public void delete(Long id) {

        ProductResponse removed = products.remove(id);

        if (removed == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found"
            );
        }
    }
}