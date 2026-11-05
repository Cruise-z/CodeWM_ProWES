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
        System.out.println("Result: " + result);
    }

    /**
     * Evaluates the given arithmetic expression using BigDecimal for precision.
     *
     * @param expression A string representing the arithmetic expression.
     * @return The result of the arithmetic expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Split the expression into operands and operators
        String[] tokens = expression.split("(?<=\\D)|(?=\\D)");
        List<String> tokenList = Arrays.asList(tokens);

        // Initialize the result with the first operand
        BigDecimal result = new BigDecimal(tokenList.get(0), MATH_CONTEXT);

        // Iterate through the tokens to perform calculations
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
                "10 + 20",
                "30 - 15",
                "5 * 6",
                "100 / 5",
                "3.14159 + 2.71828"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("15"),
                new BigDecimal("30"),
                new BigDecimal("20"),
                new BigDecimal("5.85987")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
        }

        System.out.println("All self-tests passed.");
    }
}