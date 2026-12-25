package com.example.productservice.repository;

import com.example.productservice.model.Product;

import java.util.Optional;

public interface IProductRepository {
    Product save (Product product);

    Optional<Product> findById (Long id);
}
