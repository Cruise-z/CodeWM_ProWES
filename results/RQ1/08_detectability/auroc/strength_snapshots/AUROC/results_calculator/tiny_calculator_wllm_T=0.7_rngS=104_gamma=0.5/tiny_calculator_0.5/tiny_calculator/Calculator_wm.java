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
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    /**
     * Evaluates a mathematical expression provided as a string.
     *
     * @param expression The mathematical expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1;
        BigDecimal operand2;
        BigDecimal result = BigDecimal.ZERO;
        String operator;

        try {
            operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
            operator = tokens[1];
            operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }

        switch (operator) {
            case "+":
                result = operand1.add(operand2, MATH_CONTEXT);
                break;
            case "-":
                result = operand1.subtract(operand2, MATH_CONTEXT);
                break;
            case "*":
                result = operand1.multiply(operand2, MATH_CONTEXT);
                break;
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                result = operand1.divide(operand2, MATH_CONTEXT);
                break;
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }

        return result;
    }

    /**
     * Runs a set of predefined tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.234 + 5.678",
                "10.0 - 2.5",
                "3.5 * 2.0",
                "8.0 / 4.0",
                "0.1 + 0.2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("6.912"),
                new BigDecimal("7.5"),
                new BigDecimal("7.0"),
                new BigDecimal("2.0"),
                new BigDecimal("0.3")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
        }

        System.out.println("All tests passed successfully.");
    }
}