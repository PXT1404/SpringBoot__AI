package com.iot.spring_learning_demo.dto;

import java.util.Objects;

public class CalculatorResponse {
    private final String operation;
    private final double a;
    private final double b;
    private final double result;

    public CalculatorResponse(String operation, double a, double b, double result) {
        this.operation = operation;
        this.a = a;
        this.b = b;
        this.result = result;
    }

    public String getOperation() {
        return operation;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getResult() {
        return result;
    }

}
