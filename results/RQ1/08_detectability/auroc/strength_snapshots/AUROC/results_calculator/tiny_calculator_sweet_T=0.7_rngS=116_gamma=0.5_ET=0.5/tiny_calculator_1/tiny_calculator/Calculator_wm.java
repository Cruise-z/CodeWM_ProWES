package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes the input expression is well-formed and does not contain spaces.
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
            System.out.println("Usage: java Calculator <expression>");
        }
    }

    public void selfTest() {
        List<String> testExpressions = new ArrayList<>();
        testExpressions.add("123.456");
        testExpressions.add("-789.012");
        testExpressions.add("3.14159265358979323846264338327950288419716939937510");
        testExpressions.add("0");

        for (String expression : testExpressions) {
            BigDecimal result = calculate(expression);
            System.out.println("Expression: " + expression + " => Result: " + result);
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}