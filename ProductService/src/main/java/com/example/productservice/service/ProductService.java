package com.example.productservice.service;

import com.example.productservice.dto.request.CreateProductRequest;
import com.example.productservice.dto.response.ProductResponse;
import com.example.productservice.exception.ProductNotFoundException;
import com.example.productservice.mapper.ProductMapper;
import com.example.productservice.model.Product;
import com.example.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService implements IProductService {
    private final ProductMapper productMapper;

    private final ProductRepository productRepository;

    public ProductService(ProductMapper productMapper, ProductRepository productRepository) {
        this.productMapper = productMapper;
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse create(CreateProductRequest request) {
        if (request == null){
            throw new IllegalArgumentException("Request can not be null");
        }

        Product product = productMapper.toProduct(request);

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    @Override
    public ProductResponse findById(Long id) {
        Product findedProduct = getProductOrThrow(id);

        return  productMapper.toResponse(findedProduct);
    }



    private Product getProductOrThrow (Long id){
        return productRepository.findById(id)
                .orElseThrow( () -> new ProductNotFoundException(
                        "Product " + id + " not found"
                ));
    }
}
