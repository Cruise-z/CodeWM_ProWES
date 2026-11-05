package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple expression parser for demonstration purposes
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'number1 operator number2'");
        }

        BigDecimal num1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        String operator = tokens[1];
        BigDecimal num2 = new BigDecimal(tokens[2], MATH_CONTEXT);

        switch (operator) {
            case "+":
                return num1.add(num2, MATH_CONTEXT);
            case "-":
                return num1.subtract(num2, MATH_CONTEXT);
            case "*":
                return num1.multiply(num2, MATH_CONTEXT);
            case "/":
                return num1.divide(num2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 2",
                "5 - 3",
                "4 * 2",
                "8 / 4",
                "3.14159 * 2",
                "10 / 3"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3"),
                new BigDecimal("2"),
                new BigDecimal("8"),
                new BigDecimal("2"),
                new BigDecimal("6.28318", MATH_CONTEXT),
                new BigDecimal("3.33333333333333333333333333333333", MATH_CONTEXT)
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}