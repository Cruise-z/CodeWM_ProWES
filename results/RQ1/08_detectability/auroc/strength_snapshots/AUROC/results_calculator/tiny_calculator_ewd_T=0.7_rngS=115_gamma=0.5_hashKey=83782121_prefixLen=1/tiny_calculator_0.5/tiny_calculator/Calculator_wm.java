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

        try {
            result = new BigDecimal(tokens[0], MATH_CONTEXT);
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
                        throw new IllegalArgumentException("Unsupported operator: " + operator);
                }
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new IllegalArgumentException("Malformed expression: " + expression, e);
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
            System.out.println("Usage: java Calculator <expression>");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 20",
            "50 - 20",
            "100 + 50 - 30",
            "123.45 + 67.89",
            "1000 - 500 + 250"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("30"),
            new BigDecimal("30"),
            new BigDecimal("120"),
            new BigDecimal("191.34"),
            new BigDecimal("750")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 : 
                "Test failed for expression: " + testExpressions.get(i) + ". Expected: " + expectedResults.get(i) + ", but got: " + result;
        }

        System.out.println("All tests passed.");
    }
}