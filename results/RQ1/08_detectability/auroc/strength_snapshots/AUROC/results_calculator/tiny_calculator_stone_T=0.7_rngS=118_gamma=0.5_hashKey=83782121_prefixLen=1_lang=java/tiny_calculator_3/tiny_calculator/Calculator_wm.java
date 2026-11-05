package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MC = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition and subtraction using BigDecimal
        String[] tokens = expression.split(" ");
        if (tokens.length < 3) {
            throw new IllegalArgumentException("Invalid expression");
        }

        BigDecimal leftOperand = new BigDecimal(tokens[0], MC);
        BigDecimal rightOperand = new BigDecimal(tokens[2], MC);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MC);
            case "-":
                return leftOperand.subtract(rightOperand, MC);
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + operator);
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
        List<String> testExpressions = Arrays.asList(
            "10 + 5",
            "10 - 5",
            "100 + 200",
            "100 - 50"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("15"),
            new BigDecimal("5"),
            new BigDecimal("300"),
            new BigDecimal("50")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.equals(expectedResults.get(i)) : "Test failed for expression: " + testExpressions.get(i);
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}