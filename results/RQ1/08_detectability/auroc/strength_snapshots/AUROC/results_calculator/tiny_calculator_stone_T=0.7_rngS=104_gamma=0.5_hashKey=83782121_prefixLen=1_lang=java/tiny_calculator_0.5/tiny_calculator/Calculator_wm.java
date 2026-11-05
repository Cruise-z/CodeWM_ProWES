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
     * @param expression The mathematical expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Simple implementation for demonstration purposes
            // This method assumes the expression is in the form of "a + b", "a - b", etc.
            String[] tokens = expression.split("\\s+");
            BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
            String operator = tokens[1];
            BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);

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
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid expression: " + expression, e);
        }
    }

    /**
     * Runs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.0 + 2.0",
                "5.0 - 3.0",
                "4.0 * 2.5",
                "10.0 / 2.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.0"),
                new BigDecimal("2.0"),
                new BigDecimal("10.0"),
                new BigDecimal("5.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }
}