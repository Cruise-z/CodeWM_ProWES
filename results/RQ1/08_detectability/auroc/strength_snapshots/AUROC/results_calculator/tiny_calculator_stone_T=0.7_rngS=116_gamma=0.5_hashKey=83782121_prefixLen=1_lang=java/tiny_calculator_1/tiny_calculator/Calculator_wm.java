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
     * Calculates the result of a given arithmetic expression.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression.
     */
    public BigDecimal calculate(String expression) {
        // Split the expression into operands and operators
        String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
        List<String> tokenList = Arrays.asList(tokens);

        // Initialize the result with the first operand
        BigDecimal result = new BigDecimal(tokenList.get(0), MATH_CONTEXT);

        // Iterate over the tokens and perform calculations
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
     * Runs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56",
                "7.89 - 3.21",
                "2.5 * 4.0",
                "10.0 / 2.5",
                "0.1 + 0.2",
                "5.0 - 2.5",
                "3.0 * 3.0",
                "9.0 / 3.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("5.79"),
                new BigDecimal("4.68"),
                new BigDecimal("10.0"),
                new BigDecimal("4.0"),
                new BigDecimal("0.3"),
                new BigDecimal("2.5"),
                new BigDecimal("9.0"),
                new BigDecimal("3.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }
}