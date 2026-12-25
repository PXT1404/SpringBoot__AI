package com.example.productservice.repository;

import com.example.productservice.model.Product;
import com.example.productservice.model.ProductStatus;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
@Repository
public class ProductRepository implements IProductRepository{

    private final ConcurrentHashMap<Long, Product> products =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Product save(Product product) {
        Product savedProduct = product;
        if(product.id() == null){
            Long newId = idGenerator.incrementAndGet();

            savedProduct = new Product(
                    newId,
                    product.name(),
                    product.description(),
                    product.price(),
                    product.quantity(),
                    product.category(),
                    product.quantity() == 0
                            ? ProductStatus.OUT_OF_STOCK
                            : ProductStatus.ACTIVE,
                    product.createdAt(),
                    product.updatedAt()
            );
        }
        products.put(savedProduct.id(), savedProduct);

        return savedProduct;

    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }
}
