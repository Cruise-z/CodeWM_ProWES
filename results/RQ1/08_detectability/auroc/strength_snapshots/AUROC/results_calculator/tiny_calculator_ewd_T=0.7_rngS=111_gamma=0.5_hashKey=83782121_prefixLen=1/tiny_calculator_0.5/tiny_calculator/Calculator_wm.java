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
        System.out.println("Result: " + result);
    }

    /**
     * Evaluates a mathematical expression provided as a string.
     *
     * @param expression The mathematical expression to evaluate.
     * @return The result of the evaluation as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Simple implementation for demonstration purposes
        // Supports addition and subtraction only
        expression = expression.replaceAll("\\s+", "");
        String[] tokens = expression.split("(?=[+-])");

        BigDecimal result = BigDecimal.ZERO;
        for (String token : tokens) {
            char operator = token.charAt(0);
            BigDecimal number = new BigDecimal(token.substring(1), MATH_CONTEXT);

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
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.0 + 2.0",
                "5.5 - 3.3",
                "10.0 + 20.0 - 5.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.0"),
                new BigDecimal("2.2"),
                new BigDecimal("25.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
        }

        System.out.println("All tests passed.");
    }
}