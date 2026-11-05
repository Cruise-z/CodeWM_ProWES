package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = new MathContext(10); // Precision for BigDecimal operations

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
     * Calculates the result of an arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression.
     */
    public BigDecimal calculate(String expression) {
        // Basic implementation for addition, subtraction, multiplication, and division
        String[] tokens = expression.split(" ");
        if (tokens.length < 3) {
            throw new IllegalArgumentException("Invalid expression");
        }

        BigDecimal leftOperand = new BigDecimal(tokens[0], MC);
        String operator = tokens[1];
        BigDecimal rightOperand = new BigDecimal(tokens[2], MC);

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MC);
            case "-":
                return leftOperand.subtract(rightOperand, MC);
            case "*":
                return leftOperand.multiply(rightOperand, MC);
            case "/":
                return leftOperand.divide(rightOperand, MC);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "20 - 15",
                "3 * 7",
                "14 / 2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("15"),
                new BigDecimal("5"),
                new BigDecimal("21"),
                new BigDecimal("7")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}