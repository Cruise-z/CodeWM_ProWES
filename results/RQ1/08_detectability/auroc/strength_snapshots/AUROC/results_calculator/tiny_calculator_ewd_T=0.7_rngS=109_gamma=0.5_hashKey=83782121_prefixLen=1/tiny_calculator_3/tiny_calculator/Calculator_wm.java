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
     */
    public BigDecimal calculate(String expression) {
        // Basic implementation for addition, subtraction, multiplication, and division
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format. Expected format: 'operand1 operator operand2'");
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
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, MC);
            default:
                throw new UnsupportedOperationException("Unsupported operator: " + operator);
        }
    }

    /**
     * Main entry point for the Calculator application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "123.456 + 789.012";
        System.out.println("Result of '" + expression + "': " + calculator.calculate(expression));
    }

    /**
     * Performs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "50 - 25",
                "10 * 10",
                "100 / 10",
                "3.14159 * 2",
                "100 / 0" // This should throw an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Self-test passed for '" + expression + "': " + result);
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.err.println("Self-test failed for '" + expression + "': " + e.getMessage());
            } catch (UnsupportedOperationException e) {
                System.err.println("Self-test unsupported for '" + expression + "': " + e.getMessage());
            }
        }
    }
}