package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    // Supported arithmetic operators
    private static final List<String> OPERATORS = Arrays.asList("+", "-", "*", "/");

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.5 + 4.2 * 2";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result: " + result);
    }

    /**
     * Evaluates the arithmetic expression provided as a string.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1;
        BigDecimal operand2;
        String operator;

        try {
            operand1 = new BigDecimal(tokens[0]);
            operand2 = new BigDecimal(tokens[2]);
            operator = tokens[1];
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Operands must be valid numbers");
        }

        if (!OPERATORS.contains(operator)) {
            throw new IllegalArgumentException("Unsupported operator: " + operator);
        }

        switch (operator) {
            case "+":
                return operand1.add(operand2);
            case "-":
                return operand1.subtract(operand2);
            case "*":
                return operand1.multiply(operand2);
            case "/":
                return operand1.divide(operand2, 10, RoundingMode.HALF_UP);
            default:
                throw new IllegalArgumentException("Unexpected error");
        }
    }

    /**
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.5 + 2.5",
                "5.0 - 3.2",
                "4.0 * 2.5",
                "10.0 / 2.0",
                "10.0 / 3.0" // Testing division with rounding
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("4.0"),
                new BigDecimal("1.8"),
                new BigDecimal("10.0"),
                new BigDecimal("5.0"),
                new BigDecimal("3.3333333333") // Expected rounded result
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }

        System.out.println("All tests passed.");
    }
}