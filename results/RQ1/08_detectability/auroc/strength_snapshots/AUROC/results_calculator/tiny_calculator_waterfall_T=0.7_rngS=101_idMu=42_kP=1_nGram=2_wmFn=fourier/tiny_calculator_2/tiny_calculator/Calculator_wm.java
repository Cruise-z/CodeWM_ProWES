package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // This method should parse and evaluate the arithmetic expression
        // For simplicity, we'll support basic operations: +, -, *, /
        // Example: "1.23 + 4.56 * 7.89"

        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        String[] tokens = expression.split(" ");
        if (tokens.length % 2 == 0) {
            throw new IllegalArgumentException("Invalid expression format");
        }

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
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56",
                "10.0 - 2.5",
                "3.0 * 2.0",
                "8.0 / 2.0",
                "5.0 + 3.0 * 2.0",
                "10.0 / 2.0 - 1.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("5.79"),
                new BigDecimal("7.5"),
                new BigDecimal("6.0"),
                new BigDecimal("4.0"),
                new BigDecimal("11.0"),
                new BigDecimal("4.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            BigDecimal actualResult = calculate(expression);
            assert actualResult.compareTo(expectedResult) == 0 : "Test failed for expression: " + expression;
            System.out.println("Test passed for expression: " + expression);
        }
    }
}