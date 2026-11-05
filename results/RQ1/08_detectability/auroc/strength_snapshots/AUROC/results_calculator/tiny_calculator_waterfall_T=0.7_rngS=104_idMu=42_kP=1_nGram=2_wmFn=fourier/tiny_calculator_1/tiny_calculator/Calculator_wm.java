package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of " + expression + " is: " + result);
    }

    /**
     * Evaluates the given arithmetic expression and returns the result as a BigDecimal.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }

        String[] tokens = expression.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format. Expected: <operand1> <operator> <operand2>");
        }

        BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return operand1.add(operand2, MATH_CONTEXT);
            case "-":
                return operand1.subtract(operand2, MATH_CONTEXT);
            case "*":
                return operand1.multiply(operand2, MATH_CONTEXT);
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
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
                "1.0 + 2.0",
                "5.0 - 3.0",
                "4.0 * 2.5",
                "10.0 / 2.0",
                "0.1 + 0.2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.0"),
                new BigDecimal("2.0"),
                new BigDecimal("10.0"),
                new BigDecimal("5.0"),
                new BigDecimal("0.3")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            BigDecimal result = calculate(expression);

            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + expression +
                        ". Expected: " + expectedResult + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + expression + " = " + result);
            }
        }
    }
}