package com.iot.spring_learning_demo;

import com.iot.spring_learning_demo.dto.ApiResponse;
import com.iot.spring_learning_demo.entity.Product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class SpringLearningDemoApplication {
    public static <T> void printResponse(ApiResponse<T> response) {
        if (response == null) {
            System.out.println("Response is null");
            return;
        }
        System.out.println(response.toString());
        System.out.println("------------------------------------");
    }

    public static void main(String[] args) {
        Product product = new Product(1L, "Laptop", BigDecimal.valueOf(1000.00), 200);
        ApiResponse<Product> response1 = new ApiResponse<>(true, "success", product);
        printResponse(response1);

        List<Product> products = new ArrayList<>();
        products.add(product);
        products.add(new Product(2L, "PC", BigDecimal.valueOf(2000.00), 300));
        products.add(new Product(3L, "SmartPhone", BigDecimal.valueOf(3000.00), 400));
        ApiResponse<List<Product>> response2 = new ApiResponse<>(true, "success", products);
        printResponse(response2);

        String datasheet = "Hello world";
        ApiResponse<String> response3 = new ApiResponse<>(true, "success", datasheet);
        printResponse(response3);

        Integer number = 14;
        ApiResponse<Integer> response4 = new ApiResponse<>(true, "success", number);
        printResponse(response4);
    }

}
