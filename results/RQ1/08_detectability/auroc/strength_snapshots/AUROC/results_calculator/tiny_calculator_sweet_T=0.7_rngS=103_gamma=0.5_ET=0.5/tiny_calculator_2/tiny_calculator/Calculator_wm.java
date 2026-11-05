package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple expression parser for demonstration purposes
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'number operator number'");
        }

        BigDecimal leftOperand = new BigDecimal(tokens[0], MATH_CONTEXT);
        String operator = tokens[1];
        BigDecimal rightOperand = new BigDecimal(tokens[2], MATH_CONTEXT);

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MATH_CONTEXT);
            case "-":
                return leftOperand.subtract(rightOperand, MATH_CONTEXT);
            case "*":
                return leftOperand.multiply(rightOperand, MATH_CONTEXT);
            case "/":
                return leftOperand.divide(rightOperand, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("15"),
                new BigDecimal("5"),
                new BigDecimal("50"),
                new BigDecimal("2")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length == 0) {
            System.out.println("Usage: java Calculator \"expression\"");
            return;
        }

        String expression = args[0];
        try {
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}