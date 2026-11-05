package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    // Method to evaluate arithmetic expressions
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Split expression into tokens
        String[] tokens = expression.split("\\s+");
        List<String> tokenList = Arrays.asList(tokens);

        // Check for basic arithmetic operations
        if (tokenList.size() != 3) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1;
        BigDecimal operand2;
        String operator;

        try {
            operand1 = new BigDecimal(tokenList.get(0));
            operator = tokenList.get(1);
            operand2 = new BigDecimal(tokenList.get(2));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }

        // Perform calculation based on operator
        switch (operator) {
            case "+":
                return operand1.add(operand2);
            case "-":
                return operand1.subtract(operand2);
            case "*":
                return operand1.multiply(operand2);
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, 10, RoundingMode.HALF_UP);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    // Main method to run the calculator
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "10.5 + 20.3";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "': " + result);
    }

    // Self-test method to validate functionalities
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10.5 + 20.3",
                "50 - 25.5",
                "10 * 3",
                "100 / 2",
                "3.14 * 2",
                "10 / 0" // This should throw an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for expression '" + expression + "': " + result);
            } catch (Exception e) {
                System.err.println("Test failed for expression '" + expression + "': " + e.getMessage());
            }
        }
    }
}