package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple implementation for demonstration purposes - supports addition and subtraction
        String[] tokens = expression.split("(?<=[+-])|(?<=[+-])");
        BigDecimal result = BigDecimal.ZERO;

        for (String token : tokens) {
            token = token.trim();
            if (token.startsWith("+")) {
                result = result.add(new BigDecimal(token.substring(1)), MATH_CONTEXT);
            } else if (token.startsWith("-")) {
                result = result.subtract(new BigDecimal(token.substring(1)), MATH_CONTEXT);
            } else {
                result = result.add(new BigDecimal(token), MATH_CONTEXT);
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
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.1 + 2.2",
                "3.3 - 1.1",
                "5.5 + 4.4 - 2.2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.3"),
                new BigDecimal("2.2"),
                new BigDecimal("7.7")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (result.compareTo(expectedResults.get(i)) == 0) {
                System.out.println("Test " + (i + 1) + " passed.");
            } else {
                System.err.println("Test " + (i + 1) + " failed. Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }
    }
}