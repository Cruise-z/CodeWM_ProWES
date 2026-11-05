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

        // Basic arithmetic operation pattern
        Pattern pattern = Pattern.compile("(\\d+\\.?\\d*)\\s*([-+*/])\\s*(\\d+\\.?\\d*)");
        Matcher matcher = pattern.matcher(expression);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(matcher.group(1), MC);
        String operator = matcher.group(2);
        BigDecimal operand2 = new BigDecimal(matcher.group(3), MC);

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
        String[] testExpressions = {
            "12.5 + 7.5",
            "10 - 5.2",
            "3.3 * 2",
            "10 / 2",
            "5 / 0"  // This should throw an exception
        };

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for '" + expression + "': " + result);
            } catch (Exception e) {
                System.err.println("Test failed for '" + expression + "': " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}