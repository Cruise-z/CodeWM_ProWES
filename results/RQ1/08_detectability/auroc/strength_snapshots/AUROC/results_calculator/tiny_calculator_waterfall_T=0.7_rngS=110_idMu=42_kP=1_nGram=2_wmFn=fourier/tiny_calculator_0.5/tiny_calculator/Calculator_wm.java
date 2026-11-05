package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Simple implementation for demonstration purposes
        // This method assumes the expression is a simple arithmetic operation
        // between two numbers with an operator (+, -, *, /)
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal num1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        BigDecimal num2 = new BigDecimal(tokens[2], MATH_CONTEXT);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return num1.add(num2, MATH_CONTEXT);
            case "-":
                return num1.subtract(num2, MATH_CONTEXT);
            case "*":
                return num1.multiply(num2, MATH_CONTEXT);
            case "/":
                if (num2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return num1.divide(num2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 15",
                "5 * 6",
                "100 / 5",
                "2.5 + 3.5",
                "7.2 - 2.8",
                "4.5 * 2.0",
                "10.0 / 2.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("15"),
                new BigDecimal("30"),
                new BigDecimal("20"),
                new BigDecimal("6.0"),
                new BigDecimal("4.4"),
                new BigDecimal("9.0"),
                new BigDecimal("5.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                                   ". Expected: " + expectedResults.get(i) +
                                   ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}