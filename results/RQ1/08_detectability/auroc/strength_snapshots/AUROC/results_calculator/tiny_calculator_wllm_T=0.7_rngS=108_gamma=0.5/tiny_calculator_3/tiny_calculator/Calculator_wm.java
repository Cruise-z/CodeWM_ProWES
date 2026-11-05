package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Trim whitespace from the input expression
        String trimmedExpression = expression.trim();

        // Regular expression for matching arithmetic operations
        Pattern pattern = Pattern.compile("(-?\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*(-?\\d+(\\.\\d+)?)");
        Matcher matcher = pattern.matcher(trimmedExpression);

        if (matcher.matches()) {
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
                    throw new IllegalArgumentException("Invalid operator: " + operator);
            }
        } else {
            throw new IllegalArgumentException("Invalid expression: " + trimmedExpression);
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
        // Define test cases
        String[] testExpressions = {
            "12.5 + 3.75",
            "10 - 4.2",
            "5 * 6",
            "20 / 4",
            "100 / 0" // This should throw an exception
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("16.25"),
            new BigDecimal("5.8"),
            new BigDecimal("30"),
            new BigDecimal("5")
        };

        // Perform tests
        for (int i = 0; i < testExpressions.length; i++) {
            try {
                BigDecimal result = calculate(testExpressions[i]);
                if (i < expectedResults.length && result.compareTo(expectedResults[i]) == 0) {
                    System.out.println("Test passed for expression: " + testExpressions[i]);
                } else {
                    System.out.println("Test failed for expression: " + testExpressions[i] +
                                       ". Expected: " + expectedResults[i] + ", but got: " + result);
                }
            } catch (Exception e) {
                if (i >= expectedResults.length) {
                    System.out.println("Test passed for expression: " + testExpressions[i] +
                                       ". Caught expected exception: " + e.getMessage());
                } else {
                    System.out.println("Test failed for expression: " + testExpressions[i] +
                                       ". Unexpected exception: " + e.getMessage());
                }
            }
        }
    }
}