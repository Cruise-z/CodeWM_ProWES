package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition and subtraction
        String[] tokens = expression.split("(?=[+-])");
        BigDecimal result = BigDecimal.ZERO;

        for (String token : tokens) {
            token = token.trim();
            if (token.startsWith("+")) {
                result = result.add(new BigDecimal(token.substring(1)), MATH_CONTEXT);
            } else if (token.startsWith("-")) {
                result = result.subtract(new BigDecimal(token.substring(1)), MATH_CONTEXT);
            } else {
                result = result.add(new BigDecimal(token), MATH_CONTEXT);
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
            System.out.println("Please provide an arithmetic expression as an argument.");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "1 + 2",
            "10 - 5",
            "3.5 + 4.5",
            "100 - 50 - 25",
            "20 + 30 - 10"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("3"),
            new BigDecimal("5"),
            new BigDecimal("8"),
            new BigDecimal("25"),
            new BigDecimal("40")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 : 
                "Test failed for expression: " + testExpressions.get(i) + ". Expected: " + expectedResults.get(i) + ", but got: " + result;
        }

        System.out.println("All self-tests passed.");
    }
}