package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple regex to parse expressions with two operands and one operator
        Pattern pattern = Pattern.compile("^(\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*(\\d+(\\.\\d+)?)$");
        Matcher matcher = pattern.matcher(expression.trim());

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(matcher.group(1), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(matcher.group(4), MATH_CONTEXT);
        char operator = matcher.group(3).charAt(0);

        switch (operator) {
            case '+':
                return operand1.add(operand2, MATH_CONTEXT);
            case '-':
                return operand1.subtract(operand2, MATH_CONTEXT);
            case '*':
                return operand1.multiply(operand2, MATH_CONTEXT);
            case '/':
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator");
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
        String[] testExpressions = {
            "123.456 + 789.012",
            "500 - 250",
            "30 * 4",
            "100 / 2",
            "123.456 * 789.012",
            "999.999 / 0.001"
        };

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test Expression: " + expression + " = " + result);
            } catch (Exception e) {
                System.err.println("Test Expression Error: " + expression + " -> " + e.getMessage());
            }
        }
    }
}