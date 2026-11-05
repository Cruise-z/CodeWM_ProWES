package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes that the input is well-formed and does not contain spaces
        String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() < 3 || tokenList.size() % 2 == 0) {
            throw new IllegalArgumentException("Invalid expression: " + expression);
        }

        BigDecimal result = new BigDecimal(tokenList.get(0), MATH_CONTEXT);

        for (int i = 1; i < tokenList.size(); i += 2) {
            String operator = tokenList.get(i);
            BigDecimal operand = new BigDecimal(tokenList.get(i + 1), MATH_CONTEXT);

            switch (operator) {
                case "+":
                    result = result.add(operand, MATH_CONTEXT);
                    break;
                case "-":
                    result = result.subtract(operand, MATH_CONTEXT);
                    break;
                case "*":
                    result = result.multiply(operand, MATH_CONTEXT);
                    break;
                case "/":
                    result = result.divide(operand, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        }

        return result;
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
                "123.456+789.012",
                "1000-500",
                "50*2",
                "100/2",
                "3.14159*2",
                "1000/3"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("912.468", MATH_CONTEXT),
                new BigDecimal("500", MATH_CONTEXT),
                new BigDecimal("100", MATH_CONTEXT),
                new BigDecimal("50", MATH_CONTEXT),
                new BigDecimal("6.28318", MATH_CONTEXT),
                new BigDecimal("333.333333333333333333333333333333", MATH_CONTEXT)
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (result.compareTo(expectedResults.get(i)) != 0) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                                   ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}