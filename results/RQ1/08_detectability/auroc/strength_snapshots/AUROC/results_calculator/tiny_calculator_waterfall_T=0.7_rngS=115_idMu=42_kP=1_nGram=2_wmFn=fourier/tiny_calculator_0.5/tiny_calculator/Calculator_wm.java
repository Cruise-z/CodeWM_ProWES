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

        // Split the expression into parts assuming basic operations: +, -, *, /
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
        selfTest();

        // Example usage
        String expression = "3.14159 + 2.71828 * 2 - 1.41421";
        BigDecimal result = calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 2",
                "3 - 4",
                "5 * 6",
                "7 / 8",
                "3.14159 + 2.71828",
                "10.0 - 5.5",
                "2.5 * 4.0",
                "20.0 / 4.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3"),
                new BigDecimal("-1"),
                new BigDecimal("30"),
                new BigDecimal("0.875"),
                new BigDecimal("5.85987"),
                new BigDecimal("4.5"),
                new BigDecimal("10.0"),
                new BigDecimal("5.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                                   ". Expected: " + expectedResults.get(i) +
                                   ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}