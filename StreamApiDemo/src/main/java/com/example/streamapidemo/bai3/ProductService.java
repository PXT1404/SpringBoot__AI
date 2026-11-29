package com.example.streamapidemo.bai3;

import com.example.streamapidemo.dto.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService {
    private final List<Product> products ;

    public ProductService(List<Product> products) {
        this.products = products;
    }

    public List<Product> getAllProduct(){
        return products;
    }

    public Optional<Product> findById(Long id){
        if(id == null) return Optional.empty();
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public List<Product> findByName(String name){
        if (name == null || name.isBlank()) return List.of();

        name = name.trim().toLowerCase();

        String finalName = name;
        return products.stream()
                .filter(product -> product.getName() != null &&
                        product.getName().toLowerCase().contains(finalName))
                .toList();
    }

    public List<Product> conHang (){
        return products.stream()
                .filter(product -> product.getStock() > 0)
                .toList();
    }

    public List<Product> price1to10 (){
        return products.stream()
                .filter(product ->
                        product.getPrice().compareTo(BigDecimal.valueOf(1000000)) > 0 && product.getPrice().compareTo(BigDecimal.valueOf(10000000)) < 0)
                .toList();
    }

    public List<Product> stock20 (){
        return products.stream()
                .filter(product -> product.getStock() > 20)
                .toList();
    }

    public List<Product> findByCategory (String category){
        if (category == null || category.isBlank()) return List.of();
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    public List<Product> sortByPrice(){
        return products.stream()
                .sorted(Comparator.comparing(Product::getPrice))
                .toList();
    }

    public List<Product> sortReversedByPrice(){
        return products.stream()
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .toList();
    }

    public List<Product> sortByStock(){
        return products.stream()
                .sorted(Comparator.comparing(Product::getStock))
                .toList();
    }

    public List<Product> listMaxByPrice(){
        return products.stream()
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .limit(5)
                .toList();
    }

    public Long countProduct (){
        return products.stream()
                .filter(product -> product.getName() != null)
                .count();
    }

    public Long countByStock (){
        return products.stream()
                .filter(product -> product.getStock() > 0)
                .count();
    }

    public int sumStock (){
        return products.stream()
                .mapToInt(Product::getStock)
                .sum();
    }

    public BigDecimal totalInventoryValue(){
        return products.stream()
                .map(product ->product.getPrice()
                        .multiply(BigDecimal.valueOf(product.getStock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getAveragePrice(){
        BigDecimal totalPrices = products.stream()
                .map(product -> product.getPrice())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long validCount = products.stream().count();

        return totalPrices.divide(BigDecimal.valueOf(validCount), 2, RoundingMode.HALF_UP);
    }

    public Optional<Product> minByPrice(){
        return sortByPrice().stream()
                .findFirst();
    }

    public Optional<Product> maxByPrice(){
        return sortReversedByPrice().stream()
                .findFirst();
    }

    public Map<String, List<Product>> groupByCategory() {
        return products.stream()
                .filter(p -> p.getCategory() != null)
                .collect(Collectors.groupingBy(Product::getCategory));
    }

    public Map<String, Long> countProductsByCategory() {
        return products.stream()
                .filter(p -> p.getCategory() != null)
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.counting()
                ));
    }

    public Map<String, Integer> sumStockByCategory() {
        return products.stream()
                .filter(p -> p.getCategory() != null)
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.summingInt(Product::getStock)
                ));
    }

}
