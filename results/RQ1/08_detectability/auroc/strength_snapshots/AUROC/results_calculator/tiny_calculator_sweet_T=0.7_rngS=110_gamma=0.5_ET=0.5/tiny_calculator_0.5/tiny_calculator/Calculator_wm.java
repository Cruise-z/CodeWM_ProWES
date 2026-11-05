package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes the expression is well-formed and contains only two operands and one operator.
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return operand1.add(operand2, MATH_CONTEXT);
            case "-":
                return operand1.subtract(operand2, MATH_CONTEXT);
            case "*":
                return operand1.multiply(operand2, MATH_CONTEXT);
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length == 1) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"<expression>\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 20",
            "30 - 15",
            "5 * 6",
            "20 / 4",
            "100 + 200 - 50",
            "10 * 10 / 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("30"),
            new BigDecimal("15"),
            new BigDecimal("30"),
            new BigDecimal("5"),
            new BigDecimal("250"),
            new BigDecimal("20")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (result.compareTo(expectedResult) == 0) {
                System.out.println("Test " + (i + 1) + " passed.");
            } else {
                System.out.println("Test " + (i + 1) + " failed. Expected: " + expectedResult + ", but got: " + result);
            }
        }
    }
}