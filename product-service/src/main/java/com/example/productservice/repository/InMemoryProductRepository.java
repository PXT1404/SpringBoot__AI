package com.example.productservice.repository;

import com.example.productservice.domain.Product;
import com.example.productservice.domain.ProductStatus;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final ConcurrentHashMap<Long, Product> products =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public Product save(Product product) {

        Product savedProduct = product;

        // Nếu chưa có ID thì tạo ID mới
        if (product.id() == null) {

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
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public Optional<Product> findById(Long id) {

        return Optional.ofNullable(products.get(id));
    }

    @Override
    public void deleteById(Long id) {

        products.remove(id);
    }
}