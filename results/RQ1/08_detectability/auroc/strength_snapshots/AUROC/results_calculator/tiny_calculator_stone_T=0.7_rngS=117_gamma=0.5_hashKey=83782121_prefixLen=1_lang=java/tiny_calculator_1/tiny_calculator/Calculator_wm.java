package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition and subtraction
        String[] tokens = expression.split(" ");
        BigDecimal result = BigDecimal.ZERO;

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            switch (token) {
                case "+":
                    if (i + 1 < tokens.length) {
                        result = result.add(new BigDecimal(tokens[++i], MATH_CONTEXT));
                    }
                    break;
                case "-":
                    if (i + 1 < tokens.length) {
                        result = result.subtract(new BigDecimal(tokens[++i], MATH_CONTEXT));
                    }
                    break;
                default:
                    result = new BigDecimal(token, MATH_CONTEXT);
                    break;
            }
        }
        return result;
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = String.join(" ", args);
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "50 - 20",
                "100 + 50 - 30",
                "1000 - 500 + 250"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("30"),
                new BigDecimal("120"),
                new BigDecimal("750")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.equals(expectedResults.get(i)) : "Test failed for expression: " + testExpressions.get(i);
        }
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}