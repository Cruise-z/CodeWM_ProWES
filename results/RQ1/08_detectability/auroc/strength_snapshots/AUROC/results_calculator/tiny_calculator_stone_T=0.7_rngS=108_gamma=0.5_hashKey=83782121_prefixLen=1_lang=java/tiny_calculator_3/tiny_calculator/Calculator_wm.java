package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MC = new MathContext(10);

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Basic arithmetic operation handling
        String trimmedExpression = expression.trim();
        Pattern pattern = Pattern.compile("(-?\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*(-?\\d+(\\.\\d+)?)");
        Matcher matcher = pattern.matcher(trimmedExpression);

        if (matcher.matches()) {
            BigDecimal leftOperand = new BigDecimal(matcher.group(1), MC);
            BigDecimal rightOperand = new BigDecimal(matcher.group(4), MC);
            char operator = matcher.group(3).charAt(0);

            switch (operator) {
                case '+':
                    return leftOperand.add(rightOperand, MC);
                case '-':
                    return leftOperand.subtract(rightOperand, MC);
                case '*':
                    return leftOperand.multiply(rightOperand, MC);
                case '/':
                    if (rightOperand.compareTo(BigDecimal.ZERO) == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    return leftOperand.divide(rightOperand, MC);
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        } else {
            throw new IllegalArgumentException("Invalid expression format");
        }
    }

    public void selfTest() {
        try {
            assert calculate("1 + 1").compareTo(new BigDecimal("2")) == 0 : "Test failed: 1 + 1";
            assert calculate("2 - 1").compareTo(new BigDecimal("1")) == 0 : "Test failed: 2 - 1";
            assert calculate("3 * 2").compareTo(new BigDecimal("6")) == 0 : "Test failed: 3 * 2";
            assert calculate("4 / 2").compareTo(new BigDecimal("2")) == 0 : "Test failed: 4 / 2";
            assert calculate("5.5 + 4.5").compareTo(new BigDecimal("10")) == 0 : "Test failed: 5.5 + 4.5";
            assert calculate("10 / 0").compareTo(new BigDecimal("0")) == 0 : "Test failed: Division by zero should throw exception";
        } catch (ArithmeticException e) {
            System.out.println("Caught expected ArithmeticException: " + e.getMessage());
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            try {
                BigDecimal result = calculator.calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }
}