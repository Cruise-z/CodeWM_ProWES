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
        String expression = "3.14 + 2.71";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    /**
     * Evaluates the given arithmetic expression using BigDecimal for precision.
     *
     * @param expression A string representing the arithmetic expression.
     * @return The result of the arithmetic expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid or unsupported.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple parser for basic arithmetic operations
        String[] tokens = expression.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format");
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
    }

    /**
     * Runs a suite of tests to verify the correctness of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "50 - 25",
                "10 * 10",
                "100 / 10",
                "3.14 + 2.71",
                "5.5 - 2.2",
                "3.3 * 4.4",
                "8.8 / 2.2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("25"),
                new BigDecimal("100"),
                new BigDecimal("10"),
                new BigDecimal("5.85"),
                new BigDecimal("3.3"),
                new BigDecimal("14.52"),
                new BigDecimal("4")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression '" + testExpressions.get(i) +
                        "'. Expected: " + expectedResult + ", but got: " + result);
            }
            System.out.println("Test passed for expression '" + testExpressions.get(i) + "'");
        }
    }
}