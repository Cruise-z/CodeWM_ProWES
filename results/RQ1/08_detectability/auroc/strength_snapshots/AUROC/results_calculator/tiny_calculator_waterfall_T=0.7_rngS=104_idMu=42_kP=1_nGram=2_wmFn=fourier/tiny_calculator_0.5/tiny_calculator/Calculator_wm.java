package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10); // Default precision

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
        BigDecimal result = new BigDecimal(tokens[0], MATH_CONTEXT);

        for (int i = 1; i < tokens.length; i += 2) {
            String operator = tokens[i];
            BigDecimal operand = new BigDecimal(tokens[i + 1], MATH_CONTEXT);

            switch (operator) {
                case "+":
                    result = result.add(operand, MATH_CONTEXT);
                    break;
                case "-":
                    result = result.subtract(operand, MATH_CONTEXT);
                    break;
                case "*":
                    result = result.multiply(operand, MATH_CONTEXT);
                    break;
                case "/":
                    result = result.divide(operand, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        }

        return result;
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
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 2",
                "5 - 3",
                "4 * 2",
                "8 / 2",
                "10 + 20 - 5 * 2 / 2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3"),
                new BigDecimal("2"),
                new BigDecimal("8"),
                new BigDecimal("4"),
                new BigDecimal("25")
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