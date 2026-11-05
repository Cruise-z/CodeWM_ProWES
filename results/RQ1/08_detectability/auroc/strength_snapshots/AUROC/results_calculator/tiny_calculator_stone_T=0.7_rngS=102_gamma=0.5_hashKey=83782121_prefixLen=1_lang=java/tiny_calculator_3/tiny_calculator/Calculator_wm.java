package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Basic parsing and calculation
            String[] tokens = expression.split("\\s+");
            List<String> validOperators = Arrays.asList("+", "-", "*", "/");

            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format. Expected: operand1 operator operand2");
            }

            BigDecimal operand1 = new BigDecimal(tokens[0], MC);
            BigDecimal operand2 = new BigDecimal(tokens[2], MC);
            String operator = tokens[1];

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
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56",
                "10.0 - 5.5",
                "3.3 * 2.2",
                "10.0 / 2.0",
                "123.456 + 789.012",
                "100.0 - 50.0",
                "5.0 * 5.0",
                "100.0 / 10.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("5.79"),
                new BigDecimal("4.5"),
                new BigDecimal("7.26"),
                new BigDecimal("5.0"),
                new BigDecimal("912.468"),
                new BigDecimal("50.0"),
                new BigDecimal("25.0"),
                new BigDecimal("10.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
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
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}