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
                return leftOperand.divide(rightOperand, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length == 1) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
            System.out.println("Example: java Calculator \"3.5 + 4.2\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "3.5 + 4.2",
                "10 - 2.5",
                "7 * 6",
                "8 / 2",
                "5.5 + 4.5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("7.7"),
                new BigDecimal("7.5"),
                new BigDecimal("42"),
                new BigDecimal("4"),
                new BigDecimal("10")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (result.compareTo(expectedResults.get(i)) == 0) {
                System.out.println("Test " + (i + 1) + " passed.");
            } else {
                System.out.println("Test " + (i + 1) + " failed. Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }
    }
}