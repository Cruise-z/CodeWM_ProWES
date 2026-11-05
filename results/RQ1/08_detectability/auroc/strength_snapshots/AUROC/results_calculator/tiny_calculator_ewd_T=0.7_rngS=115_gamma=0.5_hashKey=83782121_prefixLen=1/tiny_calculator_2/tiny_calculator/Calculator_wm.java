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

        try {
            return new BigDecimal(expression, MC);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid expression: " + expression, e);
        }
    }

    public void main(String[] args) {
        selfTest();

        if (args.length > 0) {
            String expression = args[0];
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Usage: java Calculator <expression>");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "123.456",
                "789.012",
                "-321.654",
                "0.000000001",
                "987654321.123456789"
        );

        for (String expression : testExpressions) {
            BigDecimal result = calculate(expression);
            System.out.println("Test Expression: " + expression + " -> Result: " + result);
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}