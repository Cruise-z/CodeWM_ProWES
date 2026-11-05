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
        Pattern pattern = Pattern.compile("(\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*(\\d+(\\.\\d+)?)");
        Matcher matcher = pattern.matcher(expression);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(matcher.group(1), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(matcher.group(4), MATH_CONTEXT);
        char operator = matcher.group(3).charAt(0);

        switch (operator) {
            case '+':
                return operand1.add(operand2, MATH_CONTEXT);
            case '-':
                return operand1.subtract(operand2, MATH_CONTEXT);
            case '*':
                return operand1.multiply(operand2, MATH_CONTEXT);
            case '/':
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operation: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();

        if (args.length > 0) {
            String expression = args[0];
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        String[] testExpressions = {
            "10 + 5",
            "20 - 7.5",
            "3.5 * 2",
            "100 / 4",
            "50 / 0" // This should throw an exception
        };

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for expression '" + expression + "': " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Test failed for expression '" + expression + "': " + e.getMessage());
            }
        }
    }
}