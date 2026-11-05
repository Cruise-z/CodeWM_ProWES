package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // This method should parse and evaluate the arithmetic expression
        // For simplicity, let's assume the expression only contains addition and subtraction
        // and numbers separated by spaces, e.g., "1.23 + 4.56 - 7.89"

        String[] tokens = expression.split(" ");
        BigDecimal result = BigDecimal.ZERO;

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i].trim();
            switch (token) {
                case "+":
                    if (i + 1 < tokens.length) {
                        result = result.add(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++;
                    }
                    break;
                case "-":
                    if (i + 1 < tokens.length) {
                        result = result.subtract(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++;
                    }
                    break;
                default:
                    // Assume it's a number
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
            System.out.println("Result: " + calculate(expression));
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56 - 7.89",
                "100.00 - 50.00 + 25.00",
                "0.1 + 0.2 - 0.3"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("-2.1"),
                new BigDecimal("75.00"),
                new BigDecimal("0.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 : "Test failed for expression: " + testExpressions.get(i);
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }
}