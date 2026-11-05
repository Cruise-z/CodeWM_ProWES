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

        try {
            return evaluateExpression(expression);
        } catch (Exception e) {
            throw new RuntimeException("Failed to evaluate expression: " + expression, e);
        }
    }

    private BigDecimal evaluateExpression(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("(?=[-+*/])|(?<=[-+*/])");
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
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 20",
            "30 - 15",
            "5 * 6",
            "100 / 5",
            "((10 + 20) * 3) - 15"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("30"),
            new BigDecimal("15"),
            new BigDecimal("30"),
            new BigDecimal("20"),
            new BigDecimal("75")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            BigDecimal actualResult = calculate(expression);

            if (!actualResult.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + expression +
                        ". Expected: " + expectedResult + ", but got: " + actualResult);
            }
        }

        System.out.println("All tests passed successfully.");
    }
}