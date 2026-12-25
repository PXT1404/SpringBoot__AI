package com.example.productservice.service;

import com.example.productservice.dto.request.CreateProductRequest;
import com.example.productservice.dto.response.ProductResponse;

public interface IProductService {
    ProductResponse create (CreateProductRequest request);

    ProductResponse findById (Long id);

}
