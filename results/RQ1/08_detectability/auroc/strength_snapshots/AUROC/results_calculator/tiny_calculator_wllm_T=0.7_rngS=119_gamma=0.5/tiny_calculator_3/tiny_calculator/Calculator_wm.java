package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10); // Default precision

    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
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
                "50 - 25",
                "3 * 4",
                "100 / 2",
                "123.456 + 654.321",
                "987.654 - 123.456",
                "12.34 * 56.78",
                "999.999 / 9"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("25"),
                new BigDecimal("12"),
                new BigDecimal("50"),
                new BigDecimal("777.777"),
                new BigDecimal("864.198"),
                new BigDecimal("700.669328").setScale(6, MATH_CONTEXT.getRoundingMode()),
                new BigDecimal("111.11").setScale(2, MATH_CONTEXT.getRoundingMode())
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