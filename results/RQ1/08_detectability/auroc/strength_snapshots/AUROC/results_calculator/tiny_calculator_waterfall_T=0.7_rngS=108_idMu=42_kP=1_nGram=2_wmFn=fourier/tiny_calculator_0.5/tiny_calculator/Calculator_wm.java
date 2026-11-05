package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    // Default MathContext for precision
    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of '" + expression + "' is: " + result);
    }

    /**
     * Evaluates a simple arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression.
     */
    public BigDecimal calculate(String expression) {
        // Split the expression into operands and operators
        String[] tokens = expression.split("(?<=[+\\-*/])|(?=[+\\-*/])");
        List<String> tokenList = Arrays.asList(tokens);

        // Initial operand
        BigDecimal result = new BigDecimal(tokenList.get(0), MATH_CONTEXT);

        // Process each operator and operand pair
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
                "1 + 1",
                "2 - 1",
                "2 * 3",
                "6 / 2",
                "3.14159 + 2.71828",
                "10.0 - 5.5",
                "2.5 * 4.0",
                "20.0 / 4.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("2"),
                new BigDecimal("1"),
                new BigDecimal("6"),
                new BigDecimal("3"),
                new BigDecimal("5.85987"),
                new BigDecimal("4.5"),
                new BigDecimal("10.0"),
                new BigDecimal("5.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            BigDecimal result = calculate(expression);

            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression '" + expression + "'. Expected: " + expectedResult + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression '" + expression + "'. Result: " + result);
            }
        }
    }
}