package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = new MathContext(10);

    /**
     * Calculates the result of a given arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to be evaluated.
     * @return The result of the arithmetic expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid or cannot be parsed.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }

        // Basic implementation for addition, subtraction, multiplication, and division
        String[] tokens = expression.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format. Expected format: operand1 operator operand2");
        }

        BigDecimal operand1 = new BigDecimal(tokens[0], MC);
        String operator = tokens[1];
        BigDecimal operand2 = new BigDecimal(tokens[2], MC);

        switch (operator) {
            case "+":
                return operand1.add(operand2, MC);
            case "-":
                return operand1.subtract(operand2, MC);
            case "*":
                return operand1.multiply(operand2, MC);
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero.");
                }
                return operand1.divide(operand2, MC);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Main method to run the calculator. It first performs self-tests and then allows for user input.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "12.345 + 67.89";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of '" + expression + "' is: " + result);
    }

    /**
     * Performs a series of self-tests to validate the functionality of the calculate method.
     * Throws an AssertionError if any test fails.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5",
                "123.456 + 789.012",
                "123.456 - 789.012",
                "123.456 * 789.012",
                "123.456 / 789.012"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("15"),
                new BigDecimal("5"),
                new BigDecimal("50"),
                new BigDecimal("2"),
                new BigDecimal("912.468"),
                new BigDecimal("-665.556"),
                new BigDecimal("97637.469312"),
                new BigDecimal("0.1564468594")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 : "Test failed for expression: " + testExpressions.get(i);
        }

        System.out.println("All self-tests passed successfully.");
    }
}