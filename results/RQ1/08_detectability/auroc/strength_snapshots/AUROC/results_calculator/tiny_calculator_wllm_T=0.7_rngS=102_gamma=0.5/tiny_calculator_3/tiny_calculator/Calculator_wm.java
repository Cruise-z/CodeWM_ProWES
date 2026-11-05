package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("\\s+");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() != 3) {
            throw new IllegalArgumentException("Expression must be in the form: 'number operator number'");
        }

        BigDecimal num1 = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
        String operator = tokenList.get(1);
        BigDecimal num2 = new BigDecimal(tokenList.get(2), MATH_CONTEXT);

        switch (operator) {
            case "+":
                return num1.add(num2, MATH_CONTEXT);
            case "-":
                return num1.subtract(num2, MATH_CONTEXT);
            case "*":
                return num1.multiply(num2, MATH_CONTEXT);
            case "/":
                if (num2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return num1.divide(num2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        // Example usage
        String expression = "12.34 + 56.78";
        System.out.println("Result of '" + expression + "' is: " + calculate(expression));
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 15",
                "5 * 6",
                "100 / 5",
                "123.456 + 654.321",
                "987.654 - 321.654",
                "123.456 * 6.789",
                "9876.54321 / 1234.56789"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("15"),
                new BigDecimal("30"),
                new BigDecimal("20"),
                new BigDecimal("777.77756"),
                new BigDecimal("666.0"),
                new BigDecimal("838.12240464"),
                new BigDecimal("8.000000251")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (result.compareTo(expectedResult) != 0) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
        }
        System.out.println("All tests passed successfully.");
    }
}