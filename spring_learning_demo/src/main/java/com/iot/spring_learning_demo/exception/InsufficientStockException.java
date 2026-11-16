package com.iot.spring_learning_demo.exception;

public class InsufficientStockException
        extends RuntimeException{
    public InsufficientStockException (String message){
        super(message);
    }
}
