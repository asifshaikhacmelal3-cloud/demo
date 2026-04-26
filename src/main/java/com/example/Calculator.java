package com.example;

public class Calculator {
    
    /**
     * Adds two numbers and returns the result.
     */
    public int add(int a, int b) {
        return a + b;
    }
    
    /**
     * Subtracts b from a and returns the result.
     */
    public int subtract(int a, int b) {
        return a - b;
    }
    
    /**
     * Multiplies two numbers and returns the result.
     */
    public int multiply(int a, int b) {
        return a * b;
    }
    
    /**
     * Divides a by b and returns the result.
     * Throws ArithmeticException if b is 0.
     */
    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }
}
