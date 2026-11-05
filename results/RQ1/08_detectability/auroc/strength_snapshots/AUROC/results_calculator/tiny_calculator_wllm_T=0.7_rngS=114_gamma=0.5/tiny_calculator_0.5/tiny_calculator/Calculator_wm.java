package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Validate and parse the expression
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple regex for basic arithmetic operations
        Pattern pattern = Pattern.compile("(\\d+\\.?\\d*)\\s*([+\\-*/])\\s*(\\d+\\.?\\d*)");
        Matcher matcher = pattern.matcher(expression);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(matcher.group(1), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(matcher.group(3), MATH_CONTEXT);
        String operator = matcher.group(2);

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

    public void selfTest() {
        // Test cases for self-testing
        String[] testExpressions = {
            "10 + 20",
            "30 - 15",
            "5 * 6",
            "25 / 5",
            "100.5 + 20.3",
            "100.5 - 20.3",
            "100.5 * 20.3",
            "100.5 / 20.3"
        };

        BigDecimal[] expectedResults = {
            new BigDecimal("30"),
            new BigDecimal("15"),
            new BigDecimal("30"),
            new BigDecimal("5"),
            new BigDecimal("120.8"),
            new BigDecimal("80.2"),
            new BigDecimal("2040.15"),
            new BigDecimal("4.96551724137931034482758620689655172413793103448275862069")
        };

        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (!result.equals(expectedResults[i])) {
                System.err.println("Test failed for expression: " + testExpressions[i] +
                                   ". Expected: " + expectedResults[i] +
                                   ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions[i]);
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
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