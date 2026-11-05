package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple regex to parse basic arithmetic expressions
        String[] tokens = expression.split("(?<=[+\\-*/])|(?<=[+\\-*/])");
        BigDecimal result = new BigDecimal(tokens[0].trim(), MATH_CONTEXT);

        for (int i = 1; i < tokens.length; i += 2) {
            String operator = tokens[i].trim();
            BigDecimal operand = new BigDecimal(tokens[i + 1].trim(), MATH_CONTEXT);

            switch (operator) {
                case "+":
                    result = result.add(operand, MATH_CONTEXT);
                    break;
                case "-":
                    result = result.subtract(operand, MATH_CONTEXT);
                    break;
                case "*":
                    result = result.multiply(operand, MATH_CONTEXT);
                    break;
                case "/":
                    result = result.divide(operand, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid operator: " + operator);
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
            "123.456 + 789.012",
            "500 - 250",
            "10 * 20",
            "100 / 2",
            "3.14159 * 2",
            "100 - 50 + 25",
            "10 * (5 + 3)",
            "100 / (5 - 3)"
        };

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Expression: " + expression + " = " + result);
            } catch (Exception e) {
                System.err.println("Test failed for expression: " + expression + " Error: " + e.getMessage());
            }
        }
    }
}