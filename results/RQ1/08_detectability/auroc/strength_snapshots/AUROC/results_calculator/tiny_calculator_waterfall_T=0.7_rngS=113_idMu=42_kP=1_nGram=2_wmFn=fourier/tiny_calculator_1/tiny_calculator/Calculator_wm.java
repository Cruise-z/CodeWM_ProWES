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
        if (args.length > 0) {
            String expression = args[0];
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        }
    }

    /**
     * Evaluates the given arithmetic expression and returns the result as a BigDecimal.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression as a BigDecimal.
     * @throws IllegalArgumentException If the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple implementation for demonstration purposes, supports addition, subtraction, multiplication, and division.
        String[] tokens = expression.split("(?=[+-/*])");
        if (tokens.length % 2 == 0) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal result = new BigDecimal(tokens[0].trim(), MATH_CONTEXT);
        for (int i = 1; i < tokens.length; i += 2) {
            String operator = tokens[i].trim();
            BigDecimal operand = new BigDecimal(tokens[i + 1].trim(), MATH_CONTEXT);

            switch (operator) {
                case "+":
                    result = result.add(operand, MATH_CONTEXT);
                    break;
                case "-":
                    result = result.subtract(operand, MATH_CONTEXT);
                    break;
                case "*":
                    result = result.multiply(operand, MATH_CONTEXT);
                    break;
                case "/":
                    result = result.divide(operand, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        }
        return result;
    }

    /**
     * Runs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56",
                "10 - 3.2",
                "7.5 * 2",
                "100 / 4",
                "3.14159 * 2.71828"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("5.79"),
                new BigDecimal("6.8"),
                new BigDecimal("15.0"),
                new BigDecimal("25.0"),
                new BigDecimal("8.539734222")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.setScale(expectedResult.scale(), result.roundingMode()).equals(expectedResult)) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}