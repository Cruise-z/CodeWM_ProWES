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
     * @param expression A string representing the mathematical expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid or unsupported.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple parser for demonstration purposes (only supports addition and subtraction)
        String[] tokens = expression.split("(?=[+-])");
        BigDecimal result = BigDecimal.ZERO;

        for (String token : tokens) {
            token = token.trim();
            char operator = '+';
            if (token.charAt(0) == '-' || token.charAt(0) == '+') {
                operator = token.charAt(0);
                token = token.substring(1).trim();
            }

            BigDecimal number;
            try {
                number = new BigDecimal(token, MATH_CONTEXT);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number format in expression: " + token);
            }

            switch (operator) {
                case '+':
                    result = result.add(number, MATH_CONTEXT);
                    break;
                case '-':
                    result = result.subtract(number, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        }

        return result;
    }

    /**
     * Runs a series of self-tests to verify the functionality of the calculate method.
     * Throws an AssertionError if any test fails.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 2",
                "5 - 3",
                "10.5 + 20.3",
                "100 - 50",
                "3.14159 + 2.71828",
                "-1 + 1",
                "0 - 0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3"),
                new BigDecimal("2"),
                new BigDecimal("30.8"),
                new BigDecimal("50"),
                new BigDecimal("5.85987"),
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 :
                    "Test failed for expression: " + testExpressions.get(i) +
                            ". Expected: " + expectedResults.get(i) + ", but got: " + result;
        }

        System.out.println("All self-tests passed.");
    }
}