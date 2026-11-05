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
        Pattern pattern = Pattern.compile("([-+]?\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*([-+]?\\d+(\\.\\d+)?)");
        Matcher matcher = pattern.matcher(trimmedExpression);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid arithmetic expression: " + expression);
        }

        // Extract operands and operator
        BigDecimal operand1 = new BigDecimal(matcher.group(1), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(matcher.group(4), MATH_CONTEXT);
        char operator = matcher.group(3).charAt(0);

        // Perform the operation
        switch (operator) {
            case '+':
                return operand1.add(operand2, MATH_CONTEXT);
            case '-':
                return operand1.subtract(operand2, MATH_CONTEXT);
            case '*':
                return operand1.multiply(operand2, MATH_CONTEXT);
            case '/':
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        // Run self-tests
        selfTest();

        // Example usage
        String expression = "3.5 + 4.2";
        BigDecimal result = calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    public void selfTest() {
        // Define test cases
        String[] testExpressions = {
            "5 + 3",
            "10 - 2",
            "6 * 4",
            "8 / 2",
            "3.5 + 4.2",
            "10.5 - 2.3",
            "6.2 * 4.8",
            "8.4 / 2.1"
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("8"),
            new BigDecimal("8"),
            new BigDecimal("24"),
            new BigDecimal("4"),
            new BigDecimal("7.7"),
            new BigDecimal("8.2"),
            new BigDecimal("29.76"),
            new BigDecimal("4")
        };

        // Run tests
        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) != 0) {
                throw new AssertionError("Test failed for expression '" + testExpressions[i] +
                    "'. Expected: " + expectedResults[i] + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression '" + testExpressions[i] + "'. Result: " + result);
            }
        }
    }
}