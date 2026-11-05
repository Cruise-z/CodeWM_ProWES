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

        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    /**
     * Evaluates a mathematical expression provided as a string.
     *
     * @param expression The mathematical expression to evaluate.
     * @return The result of the evaluated expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Split the expression into tokens
        String[] tokens = expression.split("\\s+");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() != 3) {
            throw new IllegalArgumentException("Expression must be in the form of 'operand1 operator operand2'");
        }

        BigDecimal operand1 = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(tokenList.get(2), MATH_CONTEXT);
        String operator = tokenList.get(1);

        switch (operator) {
            case "+":
                return operand1.add(operand2, MATH_CONTEXT);
            case "-":
                return operand1.subtract(operand2, MATH_CONTEXT);
            case "*":
                return operand1.multiply(operand2, MATH_CONTEXT);
            case "/":
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new UnsupportedOperationException("Unsupported operator: " + operator);
        }
    }

    /**
     * Runs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.0 + 2.0",
                "5.0 - 3.0",
                "4.0 * 2.5",
                "10.0 / 2.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.0"),
                new BigDecimal("2.0"),
                new BigDecimal("10.0"),
                new BigDecimal("5.0")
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