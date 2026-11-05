package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("(?<=\\D)|(?=\\D)");
        List<String> tokenList = Arrays.asList(tokens);

        BigDecimal result = BigDecimal.ZERO;
        BigDecimal currentNumber = BigDecimal.ZERO;
        char operation = '+';

        for (String token : tokenList) {
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                currentNumber = new BigDecimal(token, MATH_CONTEXT);
            } else if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                switch (operation) {
                    case '+':
                        result = result.add(currentNumber, MATH_CONTEXT);
                        break;
                    case '-':
                        result = result.subtract(currentNumber, MATH_CONTEXT);
                        break;
                    case '*':
                        result = result.multiply(currentNumber, MATH_CONTEXT);
                        break;
                    case '/':
                        result = result.divide(currentNumber, MATH_CONTEXT);
                        break;
                }
                operation = token.charAt(0);
                currentNumber = BigDecimal.ZERO;
            }
        }

        // Final operation
        switch (operation) {
            case '+':
                result = result.add(currentNumber, MATH_CONTEXT);
                break;
            case '-':
                result = result.subtract(currentNumber, MATH_CONTEXT);
                break;
            case '*':
                result = result.multiply(currentNumber, MATH_CONTEXT);
                break;
            case '/':
                result = result.divide(currentNumber, MATH_CONTEXT);
                break;
        }

        return result;
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = args[0];
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "1 + 2",
            "10 - 5",
            "3 * 4",
            "12 / 3",
            "10 + 20 - 5",
            "100 * 2 / 5",
            "3.5 + 2.5",
            "10.0 / 3.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("3"),
            new BigDecimal("5"),
            new BigDecimal("12"),
            new BigDecimal("4"),
            new BigDecimal("25"),
            new BigDecimal("40"),
            new BigDecimal("6"),
            new BigDecimal("3.33333333333333333333333333333333333333")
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