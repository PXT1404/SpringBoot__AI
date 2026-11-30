package com.example.streamapidemo.bai4;

import com.example.streamapidemo.dto.Product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductService {
    private final List<Product> products;

    public ProductService(List<Product> products) {
        this.products = products;
    }

    public List<Product> findByKeyword(ProductSearchCriteria productSearchCriteria){
        if (productSearchCriteria == null) return products;

        String keyword = productSearchCriteria.getKeyword() != null && !productSearchCriteria.getKeyword().isBlank()
                ? productSearchCriteria.getKeyword().trim().toLowerCase()
                : null;
        String category = (productSearchCriteria.getCategory() != null && !productSearchCriteria.getCategory().isBlank())
                ? productSearchCriteria.getCategory().trim()
                : null;

        return products.stream()
                .filter(product -> keyword == null||
                        product.getName() != null &&
                        product.getName().toLowerCase().contains(keyword))
                .filter(product -> category == null ||
                        (product.getCategory() != null && product.getCategory().equalsIgnoreCase(productSearchCriteria.getCategory())))
                .filter(product -> productSearchCriteria.getMinPrice() == null||
                        (product.getPrice().compareTo(productSearchCriteria.getMinPrice()) >= 0))
                .filter(product -> productSearchCriteria.getMinPrice() == null||
                        (product.getPrice().compareTo(productSearchCriteria.getMaxPrice())<=0))
                .filter(product -> productSearchCriteria.getInStock() == null ||
                        (productSearchCriteria.getInStock() ? product.getStock() > 0 : product.getStock() == 0))
                .sorted(Comparator.comparing(Product::getPrice, Comparator.nullsLast(Comparator.naturalOrder())))
                .limit(10)
                .toList();
    }
}
