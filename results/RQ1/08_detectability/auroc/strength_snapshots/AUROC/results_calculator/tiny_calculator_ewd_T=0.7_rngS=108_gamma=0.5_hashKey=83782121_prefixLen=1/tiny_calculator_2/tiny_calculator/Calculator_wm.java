package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Basic arithmetic operation pattern
        String regex = "([-+*/])";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(expression);

        // Splitting expression into operands and operators
        String[] tokens = pattern.split(expression);
        char[] operators = new char[matcher.groupCount()];
        int operatorIndex = 0;

        while (matcher.find()) {
            operators[operatorIndex++] = matcher.group().charAt(0);
        }

        if (tokens.length != operators.length + 1) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal result = new BigDecimal(tokens[0].trim(), MATH_CONTEXT);

        for (int i = 0; i < operators.length; i++) {
            BigDecimal nextOperand = new BigDecimal(tokens[i + 1].trim(), MATH_CONTEXT);
            char operator = operators[i];

            switch (operator) {
                case '+':
                    result = result.add(nextOperand, MATH_CONTEXT);
                    break;
                case '-':
                    result = result.subtract(nextOperand, MATH_CONTEXT);
                    break;
                case '*':
                    result = result.multiply(nextOperand, MATH_CONTEXT);
                    break;
                case '/':
                    result = result.divide(nextOperand, MATH_CONTEXT);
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
        String[] testExpressions = {
            "123 + 456",
            "789 - 123",
            "12 * 34",
            "56 / 7",
            "123 + 456 - 789 * 10 / 5"
        };

        BigDecimal[] expectedResults = {
            new BigDecimal("579"),
            new BigDecimal("666"),
            new BigDecimal("408"),
            new BigDecimal("8"),
            new BigDecimal("-11133")
        };

        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) == 0) {
                System.out.println("Test " + (i + 1) + " passed: " + testExpressions[i] + " = " + result);
            } else {
                System.out.println("Test " + (i + 1) + " failed: " + testExpressions[i] + " = " + result +
                                   ", expected: " + expectedResults[i]);
            }
        }
    }
}