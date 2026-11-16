package com.iot.spring_learning_demo.service;

import com.iot.spring_learning_demo.dto.CalculatorResponse;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public CalculatorResponse add(double a, double b) {
        return new CalculatorResponse(
                "ADD", a, b, a + b
        );
    }

    public CalculatorResponse subtract(double a, double b) {
        return new CalculatorResponse(
                "SUBTRACT", a, b, a - b
        );
    }

    public CalculatorResponse multiply(double a, double b) {
        return new CalculatorResponse(
                "MULTIPLY", a, b, a * b
        );
    }

    public CalculatorResponse divide(double a, double b) {
        if(b==0){
            throw new ArithmeticException("B phai khac 0");
        }

        return new CalculatorResponse(
                "DIVIDE", a, b, a / b
        );
    }
}
