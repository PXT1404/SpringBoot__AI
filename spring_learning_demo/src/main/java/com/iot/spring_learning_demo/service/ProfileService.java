package com.iot.spring_learning_demo.service;

import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    public void information(){
        System.out.println("name: Tien");
        System.out.println("age: 22");
        System.out.println("major: Information Technology");
        System.out.println("message: Welcome to Spring Boot");
    }
}
