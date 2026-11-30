package com.example.streamapidemo.bai3;

import com.example.streamapidemo.ProductData;
import com.example.streamapidemo.dto.Product;

import java.util.List;

import static com.fasterxml.jackson.databind.cfg.CoercionInputShape.String;

public class Main {
    public static void main(String[] args) {
        List<Product> products = ProductData.getSampleProducts();
        System.out.println(products);
        ProductService productService = new ProductService(products);

        // Nhóm 1: Tìm kiếm và lọc
        System.out.println("Danh sach cac san pham la:");
        productService.getAllProduct().forEach(System.out::println);

        System.out.println("Danh sach san pham co ten 'Laptop Gaming Asus ROG' la:");
        productService.findByName("Laptop").forEach(System.out::println);

        System.out.println("Danh sach san pham con hang:");
        productService.conHang().forEach(System.out::println);

        System.out.println("Danh sach san pham co gia tri tu 1 den 10 trieu:");
        productService.price1to10().forEach(System.out::println);

        System.out.println("Danh sach san pham co ton kho lon hon 20:");
        productService.stock20().forEach(System.out::println);

        System.out.println("Danh sach san pham co danh muc 'Electronics':");
        productService.findByCategory("Electronics").forEach(System.out::println);

        //Nhóm 2: Sắp xếp

        System.out.println("Sap xep theo gia tri tang dan:");
        productService.sortByPrice().forEach(System.out::println);

        System.out.println("Sap xep theo gia tri giam dan:");
        productService.sortReversedByPrice().forEach(System.out::println);

        System.out.println("Sap xep theo ton kho tang dan:");
        productService.sortByStock().forEach(System.out::println);

        System.out.println("Danh sach 5 sản phẩm có giá cao nhất:");
        productService.listMaxByPrice().forEach(System.out::println);

//        Nhóm 3: Thống kê

        System.out.println("Tong san pham la: " + productService.countProduct());

        System.out.println("Số sản phẩm còn hàng: " +productService.countByStock());

        System.out.println("Tổng số lượng tồn kho: " + productService.sumStock());

        System.out.println("Tổng giá trị tồn kho: " + productService.totalInventoryValue());

        System.out.println("Giá trung bình của các sản phẩm: " + productService.getAveragePrice());

        System.out.println("Sản phẩm có giá trị lớn nhất: " + productService.maxByPrice());

        System.out.println("Sản phẩm có giá trị nhỏ nhất:" + productService.minByPrice());

        // Nhóm 4 Phân nhóm

        System.out.println("Nhóm sản phẩm theo danh mục: " + productService.countProductsByCategory());

        System.out.println("Đếm số sản pẩm của từng danh mục " + productService.countProductsByCategory());

        System.out.println("Tổng tồn khi theo từng danh mục " + productService.sumStockByCategory());

    }
}
