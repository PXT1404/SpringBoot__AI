package com.iot.collection_generics;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    List<Product> productList = new ArrayList<>();

    public boolean add(Product product) {
        if (product == null || findById(product.getId()) != null) {
            return false; // Tránh null hoặc trùng ID
        }
        return productList.add(product);
    }

    // Thêm nhiều sản phẩm
    public void addAll(List<Product> products) {
        if (products == null) return;
        for (Product product : products) {
            add(product);
        }
    }

    public List<Product> getAll() {
        return new ArrayList<>(productList);
    }

    public Product findById (Long id){
        for (Product product: productList){
            if(product.getId() == id){
                return product;
            }
        }
        return null;
    }

    public Product updatePrice(Long id, double price){
        if(price <=0) return null;
        Product product = findById(id);
        if(product == null)  return null;

        product.setPrice(price);

        return product;

    }

    public boolean deleteById(Long id){
        Product product = findById(id);

        if (product == null ) return false;

        if(productList.remove(product)) return true;

        return false;
    }

    public List<Product> price1M (){
        List<Product> products = new ArrayList<>();

        for(Product product: productList){
            if(product.getPrice()>1000000){
                products.add(product);
            }
        }
        return products;
    }

    public Integer sizeProducts(){
        return productList.size();
    }
}
