package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // This method should parse and evaluate the expression
        // For simplicity, let's assume the expression is a simple addition or subtraction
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
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        }
        
        return result;
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = String.join(" ", args);
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 20",
            "50 - 20",
            "100 + 200 - 50",
            "30.5 + 20.5",
            "100 - 50.5 - 20.5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("30"),
            new BigDecimal("30"),
            new BigDecimal("150"),
            new BigDecimal("51"),
            new BigDecimal("29")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.equals(expectedResults.get(i)) : 
                "Test failed for expression: " + testExpressions.get(i) + 
                ". Expected: " + expectedResults.get(i) + ", but got: " + result;
        }

        System.out.println("All tests passed.");
    }
}