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

        if (tokens.length == 0) {
            throw new IllegalArgumentException("Invalid expression");
        }

        // Initialize result with the first operand
        BigDecimal result = new BigDecimal(tokens[0].trim(), MATH_CONTEXT);

        // Perform calculations
        for (int i = 0; i < operators.length; i++) {
            BigDecimal nextOperand = new BigDecimal(tokens[i + 1].trim(), MATH_CONTEXT);
            switch (operators[i]) {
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
                    if (nextOperand.compareTo(BigDecimal.ZERO) == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    result = result.divide(nextOperand, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operators[i]);
            }
        }

        return result;
    }

    public void main(String[] args) {
        selfTest();

        // Example usage
        String expression = "3.5 + 2.5 * 4 - 1.5 / 0.5";
        try {
            BigDecimal result = calculate(expression);
            System.out.println("Result of expression '" + expression + "' is: " + result);
        } catch (Exception e) {
            System.err.println("Error evaluating expression: " + e.getMessage());
        }
    }

    public void selfTest() {
        String[] testExpressions = {
            "10 + 5",
            "10 - 5",
            "10 * 5",
            "10 / 5",
            "3.5 + 2.5 * 4 - 1.5 / 0.5",
            "(3 + 5) * 2" // This will fail because parentheses are not supported
        };

        BigDecimal[] expectedResults = {
            new BigDecimal("15"),
            new BigDecimal("5"),
            new BigDecimal("50"),
            new BigDecimal("2"),
            new BigDecimal("12.5"),
            new BigDecimal("16") // Incorrect due to lack of parentheses support
        };

        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) == 0) {
                System.out.println("Test passed for expression: " + testExpressions[i]);
            } else {
                System.err.println("Test failed for expression: " + testExpressions[i] +
                                   ". Expected: " + expectedResults[i] + ", but got: " + result);
            }
        }
    }
}