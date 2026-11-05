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
     * Evaluates the given arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }

        try {
            // Simple parser for demonstration purposes
            String[] tokens = expression.split("\\s+");
            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format.");
            }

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
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression.", e);
        }
    }

    /**
     * Runs a set of predefined tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "50 - 25",
                "3 * 7",
                "100 / 5",
                "3.14159 + 2.71828"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("25"),
                new BigDecimal("21"),
                new BigDecimal("20"),
                new BigDecimal("5.85987")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
        }

        System.out.println("All self-tests passed successfully.");
    }
}