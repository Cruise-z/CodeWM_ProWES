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
            throw new IllegalArgumentException("Invalid expression format. Use 'operand1 operator operand2'.");
        }

        BigDecimal operand1 = new BigDecimal(tokens[0]);
        String operator = tokens[1];
        BigDecimal operand2 = new BigDecimal(tokens[2]);

        switch (operator) {
            case "+":
                return operand1.add(operand2);
            case "-":
                return operand1.subtract(operand2);
            case "*":
                return operand1.multiply(operand2);
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                return operand1.divide(operand2, 10, RoundingMode.HALF_UP);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Main method to run the calculator application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "10.5 + 20.3";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of '" + expression + "' is: " + result);
    }

    /**
     * Runs self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "50 - 25",
                "3 * 4",
                "100 / 2",
                "10.5 + 20.3",
                "50.5 - 25.2",
                "3.5 * 4.2",
                "100.5 / 2.5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("25"),
                new BigDecimal("12"),
                new BigDecimal("50"),
                new BigDecimal("30.8"),
                new BigDecimal("25.3"),
                new BigDecimal("14.7").setScale(1, RoundingMode.HALF_UP),
                new BigDecimal("40.2").setScale(1, RoundingMode.HALF_UP)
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