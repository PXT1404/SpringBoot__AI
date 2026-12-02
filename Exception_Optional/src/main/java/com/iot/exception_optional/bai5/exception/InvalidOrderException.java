package com.iot.exception_optional.bai5.exception;

public class InvalidOrderException extends RuntimeException{
    public InvalidOrderException (String message){
        super(message);
    }
}
