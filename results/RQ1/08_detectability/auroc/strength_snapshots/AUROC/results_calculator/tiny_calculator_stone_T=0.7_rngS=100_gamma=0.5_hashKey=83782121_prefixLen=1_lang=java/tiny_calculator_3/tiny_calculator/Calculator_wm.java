package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = new MathContext(10); // Default precision

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple parser for demonstration purposes
        String[] tokens = expression.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format. Expected: operand1 operator operand2");
        }

        BigDecimal operand1 = new BigDecimal(tokens[0], MC);
        String operator = tokens[1];
        BigDecimal operand2 = new BigDecimal(tokens[2], MC);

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
        List<String> testExpressions = Arrays.asList(
            "10 + 5",
            "10 - 5",
            "10 * 5",
            "10 / 5",
            "123.456 + 789.012",
            "123.456 - 789.012",
            "123.456 * 789.012",
            "123.456 / 789.012"
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Expression: " + expression + " = " + result);
            } catch (Exception e) {
                System.err.println("Error evaluating expression: " + expression + " - " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            String expression = String.join(" ", args);
            try {
                BigDecimal result = calculator.calculate(expression);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}