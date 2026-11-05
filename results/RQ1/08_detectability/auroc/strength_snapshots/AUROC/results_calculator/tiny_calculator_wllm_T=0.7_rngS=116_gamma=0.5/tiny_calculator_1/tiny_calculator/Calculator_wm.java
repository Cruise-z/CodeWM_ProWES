package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes that the input expression is well-formed and uses space as delimiter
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
        
        // Example usage
        String expression = "10.5 + 20.3 * 2";
        BigDecimal result = calculate(expression);
        System.out.println("Result of '" + expression + "' is: " + result);
    }

    public void selfTest() {
        List<String> testExpressions = new ArrayList<>();
        testExpressions.add("10 + 20");
        testExpressions.add("30 - 15");
        testExpressions.add("5 * 6");
        testExpressions.add("100 / 5");

        List<BigDecimal> expectedResults = new ArrayList<>();
        expectedResults.add(new BigDecimal("30"));
        expectedResults.add(new BigDecimal("15"));
        expectedResults.add(new BigDecimal("30"));
        expectedResults.add(new BigDecimal("20"));

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 : "Test failed for expression: " + testExpressions.get(i);
        }

        System.out.println("All tests passed successfully.");
    }
}