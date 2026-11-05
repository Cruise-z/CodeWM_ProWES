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
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Simple implementation for basic arithmetic operations
            String[] tokens = expression.split("\\s+");
            BigDecimal leftOperand = new BigDecimal(tokens[0], MATH_CONTEXT);
            String operator = tokens[1];
            BigDecimal rightOperand = new BigDecimal(tokens[2], MATH_CONTEXT);

            switch (operator) {
                case "+":
                    return leftOperand.add(rightOperand, MATH_CONTEXT);
                case "-":
                    return leftOperand.subtract(rightOperand, MATH_CONTEXT);
                case "*":
                    return leftOperand.multiply(rightOperand, MATH_CONTEXT);
                case "/":
                    return leftOperand.divide(rightOperand, MATH_CONTEXT);
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid expression: " + expression, e);
        }
    }

    /**
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 20",
            "50 - 25",
            "10 * 10",
            "100 / 10",
            "3.14159 + 2.71828"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("30"),
            new BigDecimal("25"),
            new BigDecimal("100"),
            new BigDecimal("10"),
            new BigDecimal("5.85987")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression '" + testExpressions.get(i) +
                                       "'. Expected: " + expectedResult + ", but got: " + result);
            }
        }

        System.out.println("All self-tests passed successfully.");
    }
}