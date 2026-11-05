package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // This method should parse and evaluate the given arithmetic expression
        // For simplicity, we'll support basic operations: +, -, *, /
        // Advanced parsing and error handling can be added as needed

        String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
        List<String> tokenList = Arrays.asList(tokens);

        BigDecimal result = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
        for (int i = 1; i < tokenList.size(); i += 2) {
            String operator = tokenList.get(i);
            BigDecimal operand = new BigDecimal(tokenList.get(i + 1), MATH_CONTEXT);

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
        // Entry point of the application
        selfTest();

        // Example usage
        String expression = "3.14159 + 2.71828 * 2";
        BigDecimal result = calculate(expression);
        System.out.println("Result: " + result);
    }

    public void selfTest() {
        // Self-test suite to validate functionalities
        List<String> testExpressions = Arrays.asList(
                "1 + 1",
                "2 - 1",
                "3 * 2",
                "4 / 2",
                "3.14 + 2.71",
                "10.0 / 3.0",
                "5 * (2 + 3)"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("2"),
                new BigDecimal("1"),
                new BigDecimal("6"),
                new BigDecimal("2"),
                new BigDecimal("5.85"),
                new BigDecimal("3.3333333333", MATH_CONTEXT),
                new BigDecimal("25")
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
}