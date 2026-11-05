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

    public void selfTest() {
        String[] testExpressions = {
            "12.5 + 3.2",
            "10 - 5.5",
            "2 * 7",
            "100 / 4",
            "3.14159 * 2"
        };

        BigDecimal[] expectedResults = {
            new BigDecimal("15.7"),
            new BigDecimal("4.5"),
            new BigDecimal("14"),
            new BigDecimal("25"),
            new BigDecimal("6.28318")
        };

        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) != 0) {
                System.err.println("Test failed for expression: " + testExpressions[i] +
                                   ". Expected: " + expectedResults[i] + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions[i]);
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            try {
                BigDecimal result = calculator.calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }
}