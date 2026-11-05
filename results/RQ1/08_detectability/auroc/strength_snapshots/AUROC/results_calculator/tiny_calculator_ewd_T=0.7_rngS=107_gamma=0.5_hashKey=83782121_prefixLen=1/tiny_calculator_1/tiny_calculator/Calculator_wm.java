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
        testCalculate("123.456 + 789.123", new BigDecimal("912.579"));
        testCalculate("1000 - 250", new BigDecimal("750"));
        testCalculate("50 * 50", new BigDecimal("2500"));
        testCalculate("1000 / 2", new BigDecimal("500"));

        System.out.println("All tests passed.");
    }

    private void testCalculate(String expression, BigDecimal expected) {
        BigDecimal result = calculate(expression);
        if (!result.equals(expected)) {
            throw new AssertionError("Test failed for expression '" + expression + "'. Expected: " + expected + ", but got: " + result);
        }
    }
}