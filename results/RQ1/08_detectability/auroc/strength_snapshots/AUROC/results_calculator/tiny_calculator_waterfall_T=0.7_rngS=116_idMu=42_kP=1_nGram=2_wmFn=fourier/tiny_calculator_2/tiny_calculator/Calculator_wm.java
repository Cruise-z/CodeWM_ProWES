package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition and subtraction
        // This can be extended to support more operations
        String[] tokens = expression.split(" ");
        BigDecimal result = new BigDecimal(tokens[0], MATH_CONTEXT);

        for (int i = 1; i < tokens.length; i += 2) {
            String operator = tokens[i];
            BigDecimal operand = new BigDecimal(tokens[i + 1], MATH_CONTEXT);

            switch (operator) {
                case "+":
                    result = result.add(operand, MATH_CONTEXT);
                    break;
                case "-":
                    result = result.subtract(operand, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operation: " + operator);
            }
        }

        return result;
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = String.join(" ", args);
            System.out.println("Result: " + calculate(expression));
        } else {
            System.out.println("Usage: java Calculator <expression>");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20 - 5",
                "100 - 50 + 25",
                "50 + 50 - 20 + 10"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("25"),
                new BigDecimal("75"),
                new BigDecimal("90")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.equals(expectedResults.get(i)) : 
                "Test failed for expression: " + testExpressions.get(i) + ". Expected: " + expectedResults.get(i) + ", but got: " + result;
        }

        System.out.println("All tests passed.");
    }
}