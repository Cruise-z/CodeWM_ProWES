package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple regex to parse basic arithmetic expressions
        String[] tokens = expression.split("(?<=[+\\-*/])|(?<=[+\\-*/])");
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
                    throw new IllegalArgumentException("Invalid operator: " + operator);
            }
        }

        return result;
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    public void selfTest() {
        String[] testExpressions = {
            "123.456 + 789.012",
            "1000 - 250",
            "50 * 20",
            "100 / 25",
            "3.14159 * 2",
            "100 - 50 * 2"
        };

        BigDecimal[] expectedResults = {
            new BigDecimal("912.468"),
            new BigDecimal("750"),
            new BigDecimal("1000"),
            new BigDecimal("4"),
            new BigDecimal("6.28318"),
            new BigDecimal("0")
        };

        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) == 0) {
                System.out.println("Test " + (i + 1) + " passed.");
            } else {
                System.err.println("Test " + (i + 1) + " failed. Expected: " + expectedResults[i] + ", but got: " + result);
            }
        }
    }
}