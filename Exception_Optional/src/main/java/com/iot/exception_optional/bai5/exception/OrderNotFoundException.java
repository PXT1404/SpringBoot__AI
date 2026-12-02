package com.iot.exception_optional.bai5.exception;

public class OrderNotFoundException extends RuntimeException{
    public OrderNotFoundException (String message){
        super(message);
    }
}
