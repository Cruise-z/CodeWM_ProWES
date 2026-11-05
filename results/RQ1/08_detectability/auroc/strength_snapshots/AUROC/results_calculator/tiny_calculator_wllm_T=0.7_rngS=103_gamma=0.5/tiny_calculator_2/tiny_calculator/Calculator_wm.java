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
            throw new IllegalArgumentException("Expression must be in the form 'number1 operator number2'");
        }

        BigDecimal num1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        String operator = tokens[1];
        BigDecimal num2 = new BigDecimal(tokens[2], MATH_CONTEXT);

        switch (operator) {
            case "+":
                return num1.add(num2, MATH_CONTEXT);
            case "-":
                return num1.subtract(num2, MATH_CONTEXT);
            case "*":
                return num1.multiply(num2, MATH_CONTEXT);
            case "/":
                return num1.divide(num2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length == 0) {
            System.out.println("Usage: java Calculator \"expression\"");
            return;
        }
        String expression = args[0];
        try {
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.234 + 2.345",
                "5.678 - 3.456",
                "9.876 * 0.123",
                "4.567 / 2.345"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.579", MATH_CONTEXT),
                new BigDecimal("2.222", MATH_CONTEXT),
                new BigDecimal("1.209", MATH_CONTEXT),
                new BigDecimal("1.947", MATH_CONTEXT)
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}