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
        String expression = "3.14 + 2.71";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    /**
     * Calculates the result of the given arithmetic expression.
     *
     * @param expression A string representing the arithmetic expression.
     * @return The result of the expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'number operator number'");
        }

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
    }

    /**
     * Runs a set of predefined tests to verify the correctness of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.234 + 2.345",
                "5.678 - 3.210",
                "9.876 * 0.123",
                "4.567 / 2.345"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.579", MATH_CONTEXT),
                new BigDecimal("2.468", MATH_CONTEXT),
                new BigDecimal("1.209348", MATH_CONTEXT),
                new BigDecimal("1.9478354978354978", MATH_CONTEXT)
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression '" + testExpressions.get(i) +
                        "'. Expected: " + expectedResult + ", but got: " + result);
            }
        }
        System.out.println("All tests passed.");
    }
}