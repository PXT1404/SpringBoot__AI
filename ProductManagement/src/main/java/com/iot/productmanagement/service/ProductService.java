package com.iot.productmanagement.service;

import com.iot.productmanagement.dto.Product;
import com.iot.productmanagement.exception.ProductNotFoundException;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductService {
    private final List<Product> products = new ArrayList<>();

    private void validateProduct (Product product){
        if (product == null) throw new IllegalArgumentException("Product cannot be null");

        if (product.getName() == null ||
                product.getName().isBlank()) throw new IllegalArgumentException("Product name cannot be empty");
    }

    public void createProduct (Product product){
        validateProduct(product);
        products.add(product);
    }

    private Optional<Product> findProductOptional (Long id){
        return products.stream()
                .filter(product -> product.getId() != null &&
                        product.getId().equals(id))
                .findFirst();
    }

    public Product findById (Long id){
        return findProductOptional(id)
                .orElseThrow(
                        () -> new ProductNotFoundException(
                                "Product not found " + id
                        )
                );
    }

    public List<Product> getAll (){
        return List.copyOf(products);
    }

    public void purchaseProduct (Long productId, int quantity){
        Product product = findById(productId);

        product.decreaseStock(quantity);
    }
}
