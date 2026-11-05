package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = new MathContext(10); // Default precision for BigDecimal operations

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            String expression = String.join(" ", args);
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        }
    }

    /**
     * Evaluates a mathematical expression provided as a string.
     *
     * @param expression The mathematical expression to evaluate.
     * @return The result of the evaluation as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Basic implementation for addition, subtraction, multiplication, and division
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format. Use: operand1 operator operand2");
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
     * Runs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 5",
            "10 - 5",
            "10 * 5",
            "10 / 5",
            "123.456 + 789.123",
            "123.456 - 789.123",
            "123.456 * 789.123",
            "123.456 / 789.123"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("15"),
            new BigDecimal("5"),
            new BigDecimal("50"),
            new BigDecimal("2"),
            new BigDecimal("912.579"),
            new BigDecimal("-665.667"),
            new BigDecimal("97688.744448"),
            new BigDecimal("0.156403238")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                                       ". Expected: " + expectedResults.get(i) +
                                       ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}