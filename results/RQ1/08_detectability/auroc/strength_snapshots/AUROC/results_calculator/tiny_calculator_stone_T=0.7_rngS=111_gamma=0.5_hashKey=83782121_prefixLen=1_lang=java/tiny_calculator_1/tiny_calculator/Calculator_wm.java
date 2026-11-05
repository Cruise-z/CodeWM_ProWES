package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Simple implementation for demonstration purposes
        // Supports addition, subtraction, multiplication, division
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'a op b'");
        }

        BigDecimal leftOperand = new BigDecimal(tokens[0], MC);
        BigDecimal rightOperand = new BigDecimal(tokens[2], MC);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MC);
            case "-":
                return leftOperand.subtract(rightOperand, MC);
            case "*":
                return leftOperand.multiply(rightOperand, MC);
            case "/":
                if (rightOperand.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return leftOperand.divide(rightOperand, MC);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length != 1) {
            System.out.println("Usage: java Calculator \"expression\"");
            return;
        }
        try {
            BigDecimal result = calculate(args[0]);
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 5",
            "10 - 5",
            "10 * 5",
            "10 / 5",
            "3.5 + 2.5",
            "3.5 - 2.5",
            "3.5 * 2.5",
            "3.5 / 2.5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("15"),
            new BigDecimal("5"),
            new BigDecimal("50"),
            new BigDecimal("2"),
            new BigDecimal("6.0"),
            new BigDecimal("1.0"),
            new BigDecimal("8.75"),
            new BigDecimal("1.4")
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