package com.iot.spring_learning_demo.service;


import com.iot.spring_learning_demo.dto.ProductRequest;
import com.iot.spring_learning_demo.dto.ProductResponse;
import com.iot.spring_learning_demo.dto.PurchaseRequest;
import com.iot.spring_learning_demo.entity.Product;
import com.iot.spring_learning_demo.exception.InsufficientStockException;
import com.iot.spring_learning_demo.exception.ProductNotFoundException;
import com.iot.spring_learning_demo.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(
            ProductRepository productRepository
    ) {
        this.productRepository = productRepository;
    }

    // Lấy tất cả sản phẩm
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Lấy sản phẩm theo ID
    public ProductResponse getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Không tìm thấy id " + id)
                );

        return toResponse(product);
    }

    // Tạo sản phẩm
    public ProductResponse createProduct(
            ProductRequest request
    ) {

        Product product = new Product(
                null,
                request.name(),
                request.price(),
                request.quantity()
        );

        Product savedProduct = productRepository.save(product);

        return toResponse(savedProduct);
    }

    // Cập nhật sản phẩm
    public ProductResponse updateProduct(
            Long id,
            ProductRequest request
    ) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with id " + id
                        )
                );

        product.setName(request.name());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());

        Product updatedProduct = productRepository.save(product);

        return toResponse(updatedProduct);
    }

    // Xóa sản phẩm
    public void deleteProduct(Long id) {

        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Product not found with id " + id);
        }

        productRepository.deleteById(id);
    }

    // Chuyển Entity sang Response DTO
    private ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }
    public Product purchaseProduct(Long id, PurchaseRequest request) {
        ProductResponse product  = getProductById(id);

        if (request.getQuantity() == null || request.getQuantity() <=0 ) throw new IllegalArgumentException("Số lượng sản phầm phải lớn hơn 0!");

        if(product.quantity() < request.getQuantity()){
            throw new InsufficientStockException(
                    "Insufficiend stock. Available: " + product.quantity() + ", Requested: " + request.getQuantity()
            );
        }
        Product newProduct = new Product(id, product.name(), product.price(), product.quantity() - request.getQuantity());
        productRepository.save(newProduct);
        return newProduct;
    }
}