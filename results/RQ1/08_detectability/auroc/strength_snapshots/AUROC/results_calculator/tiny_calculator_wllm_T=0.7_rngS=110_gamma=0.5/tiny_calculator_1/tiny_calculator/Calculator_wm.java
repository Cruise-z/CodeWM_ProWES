package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes that the input is well-formed and does not contain spaces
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
            String expression = args[0];
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "123.456+789.012",
                "1000-500",
                "25*4",
                "100/25",
                "3.14159*2",
                "500-123.456-789.012",
                "10*5+3-2",
                "100/25*2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("912.468"),
                new BigDecimal("500"),
                new BigDecimal("100"),
                new BigDecimal("4"),
                new BigDecimal("6.28318"),
                new BigDecimal("-412.012"),
                new BigDecimal("51"),
                new BigDecimal("8")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                System.err.println("Test failed for expression: " + testExpressions.get(i));
                System.err.println("Expected: " + expectedResult + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}