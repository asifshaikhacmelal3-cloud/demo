package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to Simple Java Project!");
        
        Calculator calculator = new Calculator();
        
        int result1 = calculator.add(10, 5);
        System.out.println("10 + 5 = " + result1);
        
        int result2 = calculator.subtract(10, 5);
        System.out.println("10 - 5 = " + result2);
        
        int result3 = calculator.multiply(10, 5);
        System.out.println("10 * 5 = " + result3);
        
        int result4 = calculator.divide(10, 5);
        System.out.println("10 / 5 = " + result4);
    }
}
