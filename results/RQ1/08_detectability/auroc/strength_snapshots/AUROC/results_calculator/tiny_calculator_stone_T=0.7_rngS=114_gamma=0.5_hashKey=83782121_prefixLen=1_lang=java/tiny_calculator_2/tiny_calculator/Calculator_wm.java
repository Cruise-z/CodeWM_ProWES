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
        Pattern pattern = Pattern.compile("(\\d+\\.?\\d*)\\s*([+\\-*/])\\s*(\\d+\\.?\\d*)");
        Matcher matcher = pattern.matcher(expression.trim());

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal leftOperand = new BigDecimal(matcher.group(1), MC);
        BigDecimal rightOperand = new BigDecimal(matcher.group(3), MC);
        String operator = matcher.group(2);

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MC);
            case "-":
                return leftOperand.subtract(rightOperand, MC);
            case "*":
                return leftOperand.multiply(rightOperand, MC);
            case "/":
                if (rightOperand.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return leftOperand.divide(rightOperand, MC);
            default:
                throw new IllegalArgumentException("Unsupported operation: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"<expression>\"");
        }
    }

    public void selfTest() {
        // Test cases for addition
        assert calculate("10 + 5").compareTo(new BigDecimal("15")) == 0 : "Test failed: 10 + 5";
        assert calculate("1.5 + 2.5").compareTo(new BigDecimal("4")) == 0 : "Test failed: 1.5 + 2.5";

        // Test cases for subtraction
        assert calculate("10 - 5").compareTo(new BigDecimal("5")) == 0 : "Test failed: 10 - 5";
        assert calculate("3.5 - 1.5").compareTo(new BigDecimal("2")) == 0 : "Test failed: 3.5 - 1.5";

        // Test cases for multiplication
        assert calculate("10 * 5").compareTo(new BigDecimal("50")) == 0 : "Test failed: 10 * 5";
        assert calculate("1.5 * 2").compareTo(new BigDecimal("3")) == 0 : "Test failed: 1.5 * 2";

        // Test cases for division
        assert calculate("10 / 5").compareTo(new BigDecimal("2")) == 0 : "Test failed: 10 / 5";
        assert calculate("3.5 / 1.5").compareTo(new BigDecimal("2.3333333333", MC)) == 0 : "Test failed: 3.5 / 1.5";

        // Division by zero test
        try {
            calculate("10 / 0");
            assert false : "Test failed: Division by zero did not throw exception";
        } catch (ArithmeticException e) {
            // Expected exception
        }

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        new Calculator().main(args);
    }
}