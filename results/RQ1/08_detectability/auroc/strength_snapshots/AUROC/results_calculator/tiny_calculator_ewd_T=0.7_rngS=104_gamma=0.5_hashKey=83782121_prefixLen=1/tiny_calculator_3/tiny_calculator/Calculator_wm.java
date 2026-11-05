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

        if (args.length > 0) {
            String expression = String.join(" ", args);
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        }
    }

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
            throw new IllegalArgumentException("Invalid expression format. Use: operand1 operator operand2");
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
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("15"),
                new BigDecimal("5"),
                new BigDecimal("50"),
                new BigDecimal("2")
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