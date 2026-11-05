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
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Split the expression into operands and operators
            String[] tokens = expression.split("(?<=\\D)|(?=\\D)");
            List<String> tokenList = Arrays.asList(tokens);

            // Simplified parser for basic arithmetic operations
            BigDecimal leftOperand = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
            BigDecimal rightOperand = new BigDecimal(tokenList.get(2), MATH_CONTEXT);
            char operator = tokenList.get(1).charAt(0);

            switch (operator) {
                case '+':
                    return leftOperand.add(rightOperand, MATH_CONTEXT);
                case '-':
                    return leftOperand.subtract(rightOperand, MATH_CONTEXT);
                case '*':
                    return leftOperand.multiply(rightOperand, MATH_CONTEXT);
                case '/':
                    return leftOperand.divide(rightOperand, MATH_CONTEXT);
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        }
    }

    /**
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56",
                "10.0 - 5.5",
                "2.5 * 4.0",
                "20.0 / 5.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("5.79"),
                new BigDecimal("4.5"),
                new BigDecimal("10.0"),
                new BigDecimal("4.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression '" + testExpressions.get(i) +
                        "'. Expected: " + expectedResult + ", but got: " + result);
            }
            System.out.println("Test passed for expression '" + testExpressions.get(i) + "'. Result: " + result);
        }
    }
}