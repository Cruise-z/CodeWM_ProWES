package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = new MathContext(10); // Precision for BigDecimal calculations

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            return new BigDecimal(expression, MC);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid expression: " + expression, e);
        }
    }

    public void main(String[] args) {
        selfTest();

        if (args.length > 0) {
            String expression = args[0];
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Usage: java Calculator <expression>");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "123.456",
                "789.012",
                "-321.654",
                "0.000001"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("123.456", MC),
                new BigDecimal("789.012", MC),
                new BigDecimal("-321.654", MC),
                new BigDecimal("0.000001", MC)
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}