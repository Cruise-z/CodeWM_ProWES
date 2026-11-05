package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Simple expression parser for demonstration purposes
            String[] tokens = expression.split("\\s+");
            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format. Expected format: operand1 operator operand2");
            }

            BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
            BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
            String operator = tokens[1];

            switch (operator) {
                case "+":
                    return operand1.add(operand2, MATH_CONTEXT);
                case "-":
                    return operand1.subtract(operand2, MATH_CONTEXT);
                case "*":
                    return operand1.multiply(operand2, MATH_CONTEXT);
                case "/":
                    if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    return operand1.divide(operand2, MATH_CONTEXT);
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "1.23 + 4.56",
            "10.0 - 5.5",
            "2.5 * 3.0",
            "10.0 / 2.0",
            "0.1 + 0.2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("5.79"),
            new BigDecimal("4.5"),
            new BigDecimal("7.5"),
            new BigDecimal("5.0"),
            new BigDecimal("0.3")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                                   ". Expected: " + expectedResults.get(i) +
                                   ", but got: " + result);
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