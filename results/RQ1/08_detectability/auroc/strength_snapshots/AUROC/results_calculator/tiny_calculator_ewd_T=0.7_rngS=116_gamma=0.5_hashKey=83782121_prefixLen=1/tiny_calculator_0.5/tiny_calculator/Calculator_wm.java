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
        System.out.println("Result of '" + expression + "' is: " + result);
    }

    /**
     * Evaluates a mathematical expression provided as a string.
     *
     * @param expression The mathematical expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Simple implementation for addition and subtraction
        String[] tokens = expression.split("(?=[+-])");
        BigDecimal result = BigDecimal.ZERO;

        for (String token : tokens) {
            token = token.trim();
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
     * Runs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.234 + 5.678",
                "10.0 - 3.14",
                "0 + 0",
                "-1.5 + 1.5",
                "100 - 50"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("6.912"),
                new BigDecimal("6.86"),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                new BigDecimal("50")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression '" + testExpressions.get(i) +
                        "'. Expected: " + expectedResult + ", but got: " + result);
            }
        }

        System.out.println("All tests passed successfully.");
    }
}