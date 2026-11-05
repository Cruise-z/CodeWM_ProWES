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
        // This can be extended to support more complex expressions and operations
        String[] tokens = expression.split(" ");
        BigDecimal result = new BigDecimal(tokens[0], MC);

        for (int i = 1; i < tokens.length; i += 2) {
            String operator = tokens[i];
            BigDecimal operand = new BigDecimal(tokens[i + 1], MC);

            switch (operator) {
                case "+":
                    result = result.add(operand, MC);
                    break;
                case "-":
                    result = result.subtract(operand, MC);
                    break;
                case "*":
                    result = result.multiply(operand, MC);
                    break;
                case "/":
                    result = result.divide(operand, MC);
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
            "10 + 5",
            "20 - 3",
            "15 * 2",
            "100 / 5",
            "10 + 5 - 3",
            "10 * 2 / 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("15"),
            new BigDecimal("17"),
            new BigDecimal("30"),
            new BigDecimal("20"),
            new BigDecimal("12"),
            new BigDecimal("4")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            assert result.equals(expectedResult) : "Test failed for expression: " + testExpressions.get(i);
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }
}