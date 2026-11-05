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
            // Basic implementation for addition and subtraction
            String[] tokens = expression.split("(?=[+-])");
            BigDecimal result = BigDecimal.ZERO;

            for (String token : tokens) {
                token = token.trim();
                char operator = token.charAt(0);
                BigDecimal number = new BigDecimal(token.substring(1), MATH_CONTEXT);

                switch (operator) {
                    case '+':
                        result = result.add(number, MATH_CONTEXT);
                        break;
                    case '-':
                        result = result.subtract(number, MATH_CONTEXT);
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported operator: " + operator);
                }
            }

            return result;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        }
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
                "1.1 + 2.2",
                "5.5 - 3.3",
                "10.0 + 20.0 - 5.0",
                "-1.5 + 3.5",
                "0.0 - 0.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("3.3"),
                new BigDecimal("2.2"),
                new BigDecimal("25.0"),
                new BigDecimal("2.0"),
                new BigDecimal("0.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }
}