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
        if (tokens.length < 3) {
            throw new IllegalArgumentException("Expression must have at least two operands and one operator.");
        }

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
                    throw new UnsupportedOperationException("Unsupported operator: " + operator);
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
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 15",
                "50 + 20 - 10",
                "100 + 50 - 25 - 25"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("15"),
                new BigDecimal("60"),
                new BigDecimal("50")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.equals(expectedResults.get(i)) : "Test failed for expression: " + testExpressions.get(i);
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }
}