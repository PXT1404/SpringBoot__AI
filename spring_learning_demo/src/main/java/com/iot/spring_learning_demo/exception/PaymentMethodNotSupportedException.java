package com.iot.spring_learning_demo.exception;

public class PaymentMethodNotSupportedException extends RuntimeException{
    public PaymentMethodNotSupportedException (String message){
        super(message);
    }
}
