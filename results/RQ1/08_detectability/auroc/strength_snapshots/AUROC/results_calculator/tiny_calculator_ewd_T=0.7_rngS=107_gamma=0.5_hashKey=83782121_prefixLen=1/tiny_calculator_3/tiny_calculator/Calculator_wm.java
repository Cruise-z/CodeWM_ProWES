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

        // Simple regex to parse basic arithmetic expressions
        String regex = "(?<number>-?\\d+(\\.\\d+)?)|(?<operator>[+\\-*/])";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(expression);

        BigDecimal leftOperand = null;
        String operator = null;
        BigDecimal rightOperand = null;

        while (matcher.find()) {
            if (matcher.group("number") != null) {
                BigDecimal number = new BigDecimal(matcher.group("number"), MATH_CONTEXT);
                if (leftOperand == null) {
                    leftOperand = number;
                } else {
                    rightOperand = number;
                }
            } else if (matcher.group("operator") != null) {
                operator = matcher.group("operator");
            }

            if (leftOperand != null && operator != null && rightOperand != null) {
                leftOperand = performOperation(leftOperand, operator, rightOperand);
                operator = null;
                rightOperand = null;
            }
        }

        if (rightOperand != null || operator != null) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return leftOperand;
    }

    private BigDecimal performOperation(BigDecimal leftOperand, String operator, BigDecimal rightOperand) {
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
                throw new UnsupportedOperationException("Unsupported operator: " + operator);
        }
    }

    public void selfTest() {
        try {
            assert calculate("3 + 5").equals(new BigDecimal("8"));
            assert calculate("10 - 2").equals(new BigDecimal("8"));
            assert calculate("4 * 5").equals(new BigDecimal("20"));
            assert calculate("20 / 4").equals(new BigDecimal("5"));
            System.out.println("All tests passed.");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            String expression = args[0];
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        }
    }
}