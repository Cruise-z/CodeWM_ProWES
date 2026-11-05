package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple regex to parse basic arithmetic operations
        Pattern pattern = Pattern.compile("(\\d+(\\.\\d+)?)([+\\-*/])(\\d+(\\.\\d+)?)");
        Matcher matcher = pattern.matcher(expression);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(matcher.group(1), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(matcher.group(4), MATH_CONTEXT);
        String operator = matcher.group(3);

        switch (operator) {
            case "+":
                return operand1.add(operand2, MATH_CONTEXT);
            case "-":
                return operand1.subtract(operand2, MATH_CONTEXT);
            case "*":
                return operand1.multiply(operand2, MATH_CONTEXT);
            case "/":
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + operator);
        }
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
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        String[] testExpressions = {
            "10.5+2.3",
            "50-20.5",
            "3.5*2",
            "10/2.5"
        };

        BigDecimal[] expectedResults = {
            new BigDecimal("12.8"),
            new BigDecimal("29.5"),
            new BigDecimal("7.0"),
            new BigDecimal("4.0")
        };

        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) == 0) {
                System.out.println("Test passed for: " + testExpressions[i] + " = " + result);
            } else {
                System.out.println("Test failed for: " + testExpressions[i] + ". Expected: " + expectedResults[i] + ", but got: " + result);
            }
        }
    }
}