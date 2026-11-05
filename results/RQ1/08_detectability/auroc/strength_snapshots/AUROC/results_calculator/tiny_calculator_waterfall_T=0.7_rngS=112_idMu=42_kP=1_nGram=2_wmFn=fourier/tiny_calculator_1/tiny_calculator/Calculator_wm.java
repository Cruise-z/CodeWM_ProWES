package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // This method should parse and evaluate the expression
        // For simplicity, let's assume the expression is a simple addition of two numbers
        // e.g., "1.23 + 4.56"
        String[] parts = expression.split("\\s+");
        if (parts.length != 3 || !"+".equals(parts[1])) {
            throw new IllegalArgumentException("Invalid expression format");
        }
        BigDecimal num1 = new BigDecimal(parts[0], MATH_CONTEXT);
        BigDecimal num2 = new BigDecimal(parts[2], MATH_CONTEXT);
        return num1.add(num2, MATH_CONTEXT);
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = String.join(" ", args);
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56",
                "10.00 + 20.00",
                "0.1 + 0.2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("5.79"),
                new BigDecimal("30.00"),
                new BigDecimal("0.3")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i));
                System.err.println("Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }

    public static void main(String[] args) {
        new Calculator().main(args);
    }
}