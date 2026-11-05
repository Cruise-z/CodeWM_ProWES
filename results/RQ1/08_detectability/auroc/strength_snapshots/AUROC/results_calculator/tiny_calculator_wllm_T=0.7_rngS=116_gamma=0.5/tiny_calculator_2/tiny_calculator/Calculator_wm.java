package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("(?<=\\D)|(?=\\D)");
        List<BigDecimal> numbers = new ArrayList<>();
        List<Character> operators = new ArrayList<>();

        for (String token : tokens) {
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                numbers.add(new BigDecimal(token, MATH_CONTEXT));
            } else if (token.length() == 1) {
                char operator = token.charAt(0);
                if ("+-*/".indexOf(operator) >= 0) {
                    operators.add(operator);
                } else {
                    throw new IllegalArgumentException("Invalid operator: " + operator);
                }
            } else {
                throw new IllegalArgumentException("Invalid token: " + token);
            }
        }

        if (numbers.size() != operators.size() + 1) {
            throw new IllegalArgumentException("Invalid expression: " + expression);
        }

        // Perform multiplication and division first
        for (int i = 0; i < operators.size(); i++) {
            char operator = operators.get(i);
            if (operator == '*' || operator == '/') {
                BigDecimal left = numbers.get(i);
                BigDecimal right = numbers.get(i + 1);
                BigDecimal result = operator == '*' ? left.multiply(right, MATH_CONTEXT) : left.divide(right, MATH_CONTEXT);
                numbers.set(i, result);
                numbers.remove(i + 1);
                operators.remove(i);
                i--; // Re-evaluate current position after removal
            }
        }

        // Perform addition and subtraction
        BigDecimal result = numbers.get(0);
        for (int i = 0; i < operators.size(); i++) {
            char operator = operators.get(i);
            BigDecimal nextNumber = numbers.get(i + 1);
            if (operator == '+') {
                result = result.add(nextNumber, MATH_CONTEXT);
            } else if (operator == '-') {
                result = result.subtract(nextNumber, MATH_CONTEXT);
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
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = new ArrayList<>();
        testExpressions.add("3 + 5");
        testExpressions.add("10 - 2");
        testExpressions.add("4 * 6");
        testExpressions.add("20 / 4");
        testExpressions.add("5 + 3 * 2");
        testExpressions.add("10 / 2 - 1");

        List<BigDecimal> expectedResults = new ArrayList<>();
        expectedResults.add(new BigDecimal("8"));
        expectedResults.add(new BigDecimal("8"));
        expectedResults.add(new BigDecimal("24"));
        expectedResults.add(new BigDecimal("5"));
        expectedResults.add(new BigDecimal("11"));
        expectedResults.add(new BigDecimal("4"));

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