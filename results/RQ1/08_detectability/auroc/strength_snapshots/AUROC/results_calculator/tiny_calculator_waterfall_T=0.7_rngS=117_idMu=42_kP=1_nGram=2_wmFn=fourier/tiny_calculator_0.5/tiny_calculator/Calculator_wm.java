package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes the input expression is well-formed and contains only numbers and operators.
        String[] tokens = expression.split("(?<=\\D)|(?=\\D)");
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
            String expression = args[0];
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error calculating expression: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56",
                "10 - 3.2",
                "2 * 5.5",
                "20 / 4",
                "10 + 20 - 5 * 2 / 1"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("5.79"),
                new BigDecimal("6.8"),
                new BigDecimal("11.0"),
                new BigDecimal("5.0"),
                new BigDecimal("25.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (result.compareTo(expectedResult) == 0) {
                System.out.println("Test " + (i + 1) + " passed.");
            } else {
                System.err.println("Test " + (i + 1) + " failed. Expected: " + expectedResult + ", but got: " + result);
            }
        }
    }
}