package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("\\s+");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'number operator number'");
        }

        BigDecimal leftOperand = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
        String operator = tokenList.get(1);
        BigDecimal rightOperand = new BigDecimal(tokenList.get(2), MATH_CONTEXT);

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MATH_CONTEXT);
            case "-":
                return leftOperand.subtract(rightOperand, MATH_CONTEXT);
            case "*":
                return leftOperand.multiply(rightOperand, MATH_CONTEXT);
            case "/":
                if (rightOperand.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return leftOperand.divide(rightOperand, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "50 - 20",
                "10 * 5",
                "100 / 10",
                "3.5 + 2.5",
                "7.5 - 2.5",
                "4.5 * 2",
                "10 / 2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("30"),
                new BigDecimal("50"),
                new BigDecimal("10"),
                new BigDecimal("6.0"),
                new BigDecimal("5.0"),
                new BigDecimal("9.0"),
                new BigDecimal("5")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                                   ". Expected: " + expectedResults.get(i) +
                                   ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}