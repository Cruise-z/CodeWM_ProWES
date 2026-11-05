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
            throw new IllegalArgumentException("Invalid expression format");
        }

        // Extract operands and operator
        BigDecimal operand1 = new BigDecimal(matcher.group(1), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(matcher.group(4), MATH_CONTEXT);
        char operator = matcher.group(3).charAt(0);

        // Perform the operation based on the operator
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
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        // Run self-tests
        selfTest();

        // Example usage
        String expression = "123.456 * 78.9";
        BigDecimal result = calculate(expression);
        System.out.println("Result of expression '" + expression + "': " + result);
    }

    public void selfTest() {
        // Define test cases
        String[] testExpressions = {
            "1 + 2",
            "5 - 3",
            "4 * 2",
            "8 / 2",
            "123.456 * 78.9",
            "100.0 / 0.0" // This should throw an exception
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("3"),
            new BigDecimal("2"),
            new BigDecimal("8"),
            new BigDecimal("4"),
            new BigDecimal("9767.8464"),
            null // No expected result for division by zero
        };

        // Run tests
        for (int i = 0; i < testExpressions.length; i++) {
            try {
                BigDecimal result = calculate(testExpressions[i]);
                if (result.compareTo(expectedResults[i]) == 0) {
                    System.out.println("Test passed for expression: " + testExpressions[i]);
                } else {
                    System.out.println("Test failed for expression: " + testExpressions[i] +
                                       ". Expected: " + expectedResults[i] + ", but got: " + result);
                }
            } catch (ArithmeticException e) {
                if (expectedResults[i] == null) {
                    System.out.println("Test passed for expression: " + testExpressions[i] + " (exception caught)");
                } else {
                    System.out.println("Test failed for expression: " + testExpressions[i] + " (unexpected exception)");
                }
            } catch (Exception e) {
                System.out.println("Test failed for expression: " + testExpressions[i] + " (unexpected exception): " + e.getMessage());
            }
        }
    }
}