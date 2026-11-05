package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result: " + result);
    }

    /**
     * Evaluates the given arithmetic expression using BigDecimal for precision.
     *
     * @param expression A string representing the arithmetic expression.
     * @return The result of the arithmetic expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Simple implementation for demonstration purposes
        // This method assumes the expression is well-formed and contains only addition and subtraction
        String[] tokens = expression.split("\\s+");
        BigDecimal result = BigDecimal.ZERO;

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            switch (token) {
                case "+":
                    if (i + 1 < tokens.length) {
                        result = result.add(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++; // Skip the next number as it's already processed
                    }
                    break;
                case "-":
                    if (i + 1 < tokens.length) {
                        result = result.subtract(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++; // Skip the next number as it's already processed
                    }
                    break;
                default:
                    result = new BigDecimal(token, MATH_CONTEXT);
                    break;
            }
        }

        return result;
    }

    /**
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 2",
                "5 - 3",
                "10.5 + 20.3",
                "100 - 50",
                "0 + 0",
                "-1 + 1",
                "3.14159 + 2.71828"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3"),
                new BigDecimal("2"),
                new BigDecimal("30.8"),
                new BigDecimal("50"),
                new BigDecimal("0"),
                new BigDecimal("0"),
                new BigDecimal("5.85987")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (result.compareTo(expectedResults.get(i)) == 0) {
                System.out.println("Test " + (i + 1) + " passed.");
            } else {
                System.out.println("Test " + (i + 1) + " failed. Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }
    }
}