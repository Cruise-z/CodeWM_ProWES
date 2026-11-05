package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        try {
            return new BigDecimal(expression, MATH_CONTEXT);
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
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = new ArrayList<>();
        testExpressions.add("123.456");
        testExpressions.add("789.012");
        testExpressions.add("123.456 + 789.012");
        testExpressions.add("789.012 - 123.456");
        testExpressions.add("123.456 * 789.012");
        testExpressions.add("789.012 / 123.456");

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Expression: " + expression + " = " + result);
            } catch (IllegalArgumentException e) {
                System.err.println("Error in expression: " + expression + " - " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}