package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Simple implementation for demonstration purposes
        // This method assumes the expression is a simple arithmetic operation
        // between two numbers separated by an operator (+, -, *, /)
        String[] tokens = expression.split("(?=[+-\\*/])|(?<=[+-\\*/])");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form of 'number operator number'");
        }

        BigDecimal leftOperand = new BigDecimal(tokens[0].trim(), MATH_CONTEXT);
        BigDecimal rightOperand = new BigDecimal(tokens[2].trim(), MATH_CONTEXT);
        char operator = tokens[1].charAt(0);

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
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = args[0];
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 15",
                "5 * 6",
                "20 / 4",
                "100 + 200 - 50",
                "50 * 2 / 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("15"),
                new BigDecimal("30"),
                new BigDecimal("5"),
                new BigDecimal("150"),
                new BigDecimal("20")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            BigDecimal result = calculate(expression);
            assert result.compareTo(expectedResult) == 0 : "Test failed for expression: " + expression;
        }

        System.out.println("All tests passed.");
    }
}