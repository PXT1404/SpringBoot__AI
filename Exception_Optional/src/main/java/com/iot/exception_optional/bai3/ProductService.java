package com.iot.exception_optional.bai3;

import com.iot.exception_optional.Product;
import com.iot.exception_optional.exception.ProductNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductService {
    private final List<Product> products ;

    public ProductService(List<Product> products) {
        this.products = products;
    }


    public Optional<Product> findById(Long id){
        if(id == null) return Optional.empty();
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }
}
