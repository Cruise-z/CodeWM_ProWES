package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    /**
     * Calculates the result of the given arithmetic expression.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format. Use 'number operator number'.");
        }

        BigDecimal num1;
        BigDecimal num2;
        String operator;

        try {
            num1 = new BigDecimal(tokens[0]);
            operator = tokens[1];
            num2 = new BigDecimal(tokens[2]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression.", e);
        }

        switch (operator) {
            case "+":
                return num1.add(num2);
            case "-":
                return num1.subtract(num2);
            case "*":
                return num1.multiply(num2);
            case "/":
                if (num2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero.");
                }
                return num1.divide(num2, 10, RoundingMode.HALF_UP);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Main method to run the calculator.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "10.5 + 20.3";
        System.out.println("Result of '" + expression + "': " + calculator.calculate(expression));
    }

    /**
     * Runs self-tests to validate the calculator's functionality.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 15",
                "5 * 6",
                "100 / 5",
                "7.5 + 2.5",
                "10 - 2.5",
                "3.5 * 2",
                "10 / 2.5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("15"),
                new BigDecimal("30"),
                new BigDecimal("20"),
                new BigDecimal("10"),
                new BigDecimal("7.5"),
                new BigDecimal("7"),
                new BigDecimal("4")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }

        System.out.println("All self-tests passed successfully.");
    }
}