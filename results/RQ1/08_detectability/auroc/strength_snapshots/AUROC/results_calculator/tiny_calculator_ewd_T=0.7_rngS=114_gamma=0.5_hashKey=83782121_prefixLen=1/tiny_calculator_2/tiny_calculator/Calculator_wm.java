package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MC = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Validate and parse the expression
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Regular expression for basic arithmetic operations
        String regex = "^\\s*(-?\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*(-?\\d+(\\.\\d+)?)\\s*$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(expression);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(matcher.group(1), MC);
        BigDecimal operand2 = new BigDecimal(matcher.group(4), MC);
        String operator = matcher.group(3);

        switch (operator) {
            case "+":
                return operand1.add(operand2, MC);
            case "-":
                return operand1.subtract(operand2, MC);
            case "*":
                return operand1.multiply(operand2, MC);
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, MC);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void selfTest() {
        try {
            // Test addition
            assert calculate("1.5 + 2.5").compareTo(new BigDecimal("4.0")) == 0;

            // Test subtraction
            assert calculate("5 - 3").compareTo(new BigDecimal("2")) == 0;

            // Test multiplication
            assert calculate("2 * 3.5").compareTo(new BigDecimal("7.0")) == 0;

            // Test division
            assert calculate("10 / 2").compareTo(new BigDecimal("5")) == 0;

            // Test negative numbers
            assert calculate("-5 + 3").compareTo(new BigDecimal("-2")) == 0;

            // Test decimal numbers
            assert calculate("0.1 + 0.2").compareTo(new BigDecimal("0.3", MC)) == 0;

            System.out.println("All tests passed successfully.");
        } catch (AssertionError e) {
            System.err.println("Test failed: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An error occurred during testing: " + e.getMessage());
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
        }
    }
}