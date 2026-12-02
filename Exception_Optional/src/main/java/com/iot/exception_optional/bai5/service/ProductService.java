package com.iot.exception_optional.bai5.service;

import com.iot.exception_optional.Product;
import com.iot.exception_optional.bai5.exception.ProductNotFoundException;

import java.math.BigDecimal;
import java.util.List;

public class ProductService {
    private final List<Product> products;

    public ProductService(List<Product> products) {
        this.products = products;
    }

    public void create(Product product) {
        if (product == null) throw new ProductNotFoundException("Product cannot be null");

        if (product.getId() == null ||
                product.getName() == null ||
                product.getName().isBlank() ||
                product.getPrice() == null ||
                product.getPrice().compareTo(BigDecimal.ZERO) <= 0 ||
                product.getStock() <= 0) {
            throw new ProductNotFoundException("Phai du cac thuoc tinh cua Product");
        }


    }
}
