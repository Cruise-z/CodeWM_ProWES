package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split(" ");
        List<BigDecimal> numbers = new ArrayList<>();
        List<Character> operators = new ArrayList<>();

        for (String token : tokens) {
            switch (token) {
                case "+":
                case "-":
                case "*":
                case "/":
                    operators.add(token.charAt(0));
                    break;
                default:
                    try {
                        numbers.add(new BigDecimal(token, MATH_CONTEXT));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number format: " + token);
                    }
            }
        }

        if (numbers.size() != operators.size() + 1) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal result = numbers.get(0);
        for (int i = 0; i < operators.size(); i++) {
            char operator = operators.get(i);
            BigDecimal nextNumber = numbers.get(i + 1);

            switch (operator) {
                case '+':
                    result = result.add(nextNumber, MATH_CONTEXT);
                    break;
                case '-':
                    result = result.subtract(nextNumber, MATH_CONTEXT);
                    break;
                case '*':
                    result = result.multiply(nextNumber, MATH_CONTEXT);
                    break;
                case '/':
                    if (nextNumber.compareTo(BigDecimal.ZERO) == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    result = result.divide(nextNumber, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        }

        return result;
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
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = new ArrayList<>();
        testExpressions.add("10 + 20");
        testExpressions.add("30 - 15");
        testExpressions.add("5 * 6");
        testExpressions.add("20 / 4");

        List<BigDecimal> expectedResults = new ArrayList<>();
        expectedResults.add(new BigDecimal("30"));
        expectedResults.add(new BigDecimal("15"));
        expectedResults.add(new BigDecimal("30"));
        expectedResults.add(new BigDecimal("5"));

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (result.compareTo(expectedResults.get(i)) == 0) {
                System.out.println("Test passed for: " + testExpressions.get(i));
            } else {
                System.err.println("Test failed for: " + testExpressions.get(i) + ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }
    }
}