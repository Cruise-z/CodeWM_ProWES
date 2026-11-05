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
        System.out.println("Result of '" + expression + "' is: " + result);
    }

    /**
     * Calculates the result of a given arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Split the expression into operands and operators
        String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() % 2 == 0 || tokenList.isEmpty()) {
            throw new IllegalArgumentException("Invalid expression: " + expression);
        }

        BigDecimal result = new BigDecimal(tokenList.get(0), MATH_CONTEXT);

        for (int i = 1; i < tokenList.size(); i += 2) {
            String operator = tokenList.get(i);
            BigDecimal operand = new BigDecimal(tokenList.get(i + 1), MATH_CONTEXT);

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
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 10",
                "5 * 6",
                "100 / 5",
                "3.14159 + 2.71828",
                "100.0 / 3.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("20"),
                new BigDecimal("30"),
                new BigDecimal("20"),
                new BigDecimal("5.85987"),
                new BigDecimal("33.33333333333333333333333333333333")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);

            if (result.compareTo(expectedResult) != 0) {
                System.err.println("Test failed for expression: " + testExpressions.get(i));
                System.err.println("Expected: " + expectedResult + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}