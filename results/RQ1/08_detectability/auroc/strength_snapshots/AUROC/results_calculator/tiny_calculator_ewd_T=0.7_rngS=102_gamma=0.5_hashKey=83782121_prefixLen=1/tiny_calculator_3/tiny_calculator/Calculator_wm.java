package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Basic parsing and calculation
            String[] tokens = expression.split("\\s+");
            List<String> validOperators = Arrays.asList("+", "-", "*", "/");

            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format. Expected: operand1 operator operand2");
            }

            BigDecimal operand1 = new BigDecimal(tokens[0], MC);
            BigDecimal operand2 = new BigDecimal(tokens[2], MC);
            String operator = tokens[1];

            if (!validOperators.contains(operator)) {
                throw new IllegalArgumentException("Invalid operator. Supported operators: +, -, *, /");
            }

            switch (operator) {
                case "+":
                    return operand1.add(operand2, MC);
                case "-":
                    return operand1.subtract(operand2, MC);
                case "*":
                    return operand1.multiply(operand2, MC);
                case "/":
                    return operand1.divide(operand2, MC);
                default:
                    throw new IllegalArgumentException("Unexpected error in calculation");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }
    }

    public void selfTest() {
        try {
            // Test cases for addition
            assert calculate("1.1 + 2.2").compareTo(new BigDecimal("3.3", MC)) == 0 : "Addition test failed";

            // Test cases for subtraction
            assert calculate("5.5 - 3.3").compareTo(new BigDecimal("2.2", MC)) == 0 : "Subtraction test failed";

            // Test cases for multiplication
            assert calculate("2.5 * 4.0").compareTo(new BigDecimal("10.0", MC)) == 0 : "Multiplication test failed";

            // Test cases for division
            assert calculate("10.0 / 2.0").compareTo(new BigDecimal("5.0", MC)) == 0 : "Division test failed";

            System.out.println("All tests passed successfully.");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length != 1) {
            System.out.println("Usage: java Calculator \"operand1 operator operand2\"");
            return;
        }

        String expression = args[0];
        try {
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}