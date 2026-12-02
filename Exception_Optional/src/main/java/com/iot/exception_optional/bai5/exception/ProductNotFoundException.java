package com.iot.exception_optional.bai5.exception;

public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException (String message){
        super(message);
    }
}
