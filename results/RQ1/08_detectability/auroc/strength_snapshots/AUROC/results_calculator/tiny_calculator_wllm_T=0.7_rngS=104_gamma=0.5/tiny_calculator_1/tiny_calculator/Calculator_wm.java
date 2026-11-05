package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    /**
     * Evaluates a mathematical expression provided as a string.
     *
     * @param expression A string representing the mathematical expression.
     * @return The result of the expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Simple implementation for basic arithmetic operations
            String[] tokens = expression.split("\\s+");
            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format");
            }

            BigDecimal leftOperand = new BigDecimal(tokens[0], MATH_CONTEXT);
            BigDecimal rightOperand = new BigDecimal(tokens[2], MATH_CONTEXT);
            String operator = tokens[1];

            switch (operator) {
                case "+":
                    return leftOperand.add(rightOperand, MATH_CONTEXT);
                case "-":
                    return leftOperand.subtract(rightOperand, MATH_CONTEXT);
                case "*":
                    return leftOperand.multiply(rightOperand, MATH_CONTEXT);
                case "/":
                    return leftOperand.divide(rightOperand, MATH_CONTEXT);
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }
    }

    /**
     * Runs a set of predefined tests to validate the functionality of the calculate method.
     * Throws an AssertionError if any test fails.
     */
    public void selfTest() {
        List<String[]> testCases = Arrays.asList(
                new String[]{"3.14159 + 2.71828", "5.85987"},
                new String[]{"10 - 5", "5"},
                new String[]{"4 * 3", "12"},
                new String[]{"20 / 4", "5"}
        );

        for (String[] testCase : testCases) {
            String expression = testCase[0];
            BigDecimal expected = new BigDecimal(testCase[1], MATH_CONTEXT);
            BigDecimal actual = calculate(expression);

            assert actual.compareTo(expected) == 0 : "Test failed for expression: " + expression + ". Expected: " + expected + ", but got: " + actual;
        }

        System.out.println("All self-tests passed.");
    }
}