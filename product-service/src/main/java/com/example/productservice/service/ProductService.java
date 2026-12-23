package com.example.productservice.service;

import com.example.productservice.domain.Product;
import com.example.productservice.domain.ProductStatus;
import com.example.productservice.dto.request.CreateProductRequest;
import com.example.productservice.dto.request.PatchProductRequest;
import com.example.productservice.dto.request.UpdateProductRequest;
import com.example.productservice.dto.response.PageResponse;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.mapper.ProductMapper;
import com.example.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    public ProductService(
            ProductRepository productRepository,
            ProductMapper productMapper
    ) {

        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    // 1. Tạo sản phẩm
    public ProductResponse create(CreateProductRequest request) {

        if(request == null ){
            throw new IllegalArgumentException("Chua co thong tin san pham");
        }

        if (request.quantity() < 0){
            throw new IllegalArgumentException("Quantity is not 0");
        }

        if(request.price() == null
                || request.price().compareTo(BigDecimal.ZERO) <= 0){
            throw new ProductNotFoundException("Price is than 0");
        }

        Product product = productMapper.toProduct(request);


        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    // 2. Lấy danh sách sản phẩm
    public List<ProductResponse> findAll() {

        return productRepository.findAll()
                .stream()
                .filter(product -> product.status() == ProductStatus.ACTIVE)
                .map(productMapper::toResponse)
                .toList();
    }

    // 3. Lấy chi tiết sản phẩm
    public ProductResponse findById(Long id) {

        Product product = getProductOrThrow(id);

        return productMapper.toResponse(product);
    }

    // 4. Cập nhật toàn bộ sản phẩm
    public ProductResponse update(
            Long id,
            UpdateProductRequest request
    ) {

        // Kiểm tra sản phẩm tồn tại
        getProductOrThrow(id);

        // Chuyển Request thành Product
        Product updatedProduct = productMapper.toProduct(id, request);

        // Lưu dữ liệu mới
        Product savedProduct = productRepository.save(updatedProduct);

        return productMapper.toResponse(savedProduct);
    }

    // 5. Cập nhật một phần sản phẩm
    public ProductResponse patch(
            Long id,
            PatchProductRequest request
    ) {

        Product currentProduct = getProductOrThrow(id);

        Product updatedProduct = productMapper.applyPatch(
                currentProduct,
                request
        );

        Product savedProduct = productRepository.save(updatedProduct);

        return productMapper.toResponse(savedProduct);
    }

    // 6. Xóa sản phẩm
    public void delete(Long id) {

        getProductOrThrow(id);

        productRepository.deleteById(id);
    }

    // 7. Search
    public PageResponse<ProductResponse> getProducts(
            int page,
            int size,
            String keyword,
            String category,
            ProductStatus status
    ) {
        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page must be greater than or equal to 0"
            );
        }

        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException(
                    "Size must be between 1 and 100"
            );
        }

        // Lấy dữ liệu từ Repository và sắp xếp theo id
        List<Product> products = productRepository.findAll();

        products = products.stream()
                .sorted(Comparator.comparing(Product::id))
                .toList();

        // Lọc theo keyword
        if(keyword != null && !keyword.isBlank()){
            String normalizedKeyword = keyword.trim().toLowerCase();

            products = products.stream()
                    .filter(product ->
                            product.name() != null
                    && product.name().toLowerCase().contains(normalizedKeyword))
                    .toList();

        }

        // Lọc theo category
        if(category != null && !category.isBlank()){
            products = products.stream()
                    .filter(product ->
                            product.category().equalsIgnoreCase(category.trim()))
                    .toList();
        }

        // Lọc theo status
        if (status != null){
            products = products.stream()
                    .filter(product -> product.status() == status)
                    .toList();
        }

        long totalElements = products.size();

        int totalPages = (int) Math.ceil(
                (double) totalElements/size
        );

        long offset = (long) page * size;

        int start = (int) Math.min(offset, totalElements);

        int end = (int) Math.min(
                offset + size,
                totalElements
        );

        List<Product> pageProducts = products.subList(start, end);

        List<ProductResponse> content = pageProducts.stream()
                .map(productMapper::toResponse)
                .toList();

        return new PageResponse<>(
                content, page, size, totalElements, totalPages, page< totalPages -1, page > 0
        );

    }
    // Hàm dùng chung để kiểm tra sản phẩm
    private Product getProductOrThrow(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product " + id  + " not found"
                ));
    }
}