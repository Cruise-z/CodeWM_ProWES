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

        if (tokenList.size() % 2 == 0 || tokenList.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression");
        }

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
                    throw new IllegalArgumentException("Unsupported operation: " + operator);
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
        // Basic tests for addition, subtraction, multiplication, and division
        List<String> testExpressions = Arrays.asList(
                "1.234 + 2.345",
                "5.678 - 3.210",
                "9.876 * 0.123",
                "4.321 / 2.109"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.579"),
                new BigDecimal("2.468"),
                new BigDecimal("1.206948"),
                new BigDecimal("2.04876435")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            BigDecimal result = calculate(expression);
            assert result.compareTo(expectedResult) == 0 : "Test failed for expression: " + expression;
        }

        System.out.println("All tests passed!");
    }
}