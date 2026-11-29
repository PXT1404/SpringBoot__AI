package com.example.streamapidemo.service;

import com.example.streamapidemo.dto.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {
    private final List<Product> products;

    public ProductService(List<Product> products) {
        this.products = products;
    }

    public List<Product> findAll(){
        return products;
    }

    public List<Product> findAvailableProducts(){
        return products.stream()
                .filter(product -> product.getStock()>0)
                .toList();
    }

    public Optional<Product> findById(Long id){
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    // Lấy sản phẩm có giá lớn hơn một mức xác định
    public List<Product> findProductsByMinPrice(BigDecimal price){
        return products.stream()
                .filter(product ->
                        product.getPrice().compareTo(price) >=0)
                .toList();
    }

    public List<Product> sortByPriceAscending() {
        return products.stream()
                .sorted((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()))
                .toList();
    }

    public List<String> getProductNames() {
        return products.stream()
                .map(Product::getName)
                .toList();
    }

    public Map<String, Long> countByCategory(){
        return products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.counting()
                ));
    }

    //Tinh tong ton kho
    public BigDecimal calculateInventoryValue(){
        return products.stream()
                .map(product ->
                        product.getPrice().multiply(
                                BigDecimal.valueOf(product.getStock())
                        ))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
