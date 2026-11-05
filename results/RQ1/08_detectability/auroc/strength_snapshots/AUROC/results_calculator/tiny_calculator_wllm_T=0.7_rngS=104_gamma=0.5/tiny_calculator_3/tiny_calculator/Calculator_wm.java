package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.14 + 2.71";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("\\s+");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'number operator number'");
        }

        BigDecimal operand1 = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
        String operator = tokenList.get(1);
        BigDecimal operand2 = new BigDecimal(tokenList.get(2), MATH_CONTEXT);

        switch (operator) {
            case "+":
                return operand1.add(operand2, MATH_CONTEXT);
            case "-":
                return operand1.subtract(operand2, MATH_CONTEXT);
            case "*":
                return operand1.multiply(operand2, MATH_CONTEXT);
            case "/":
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 15",
                "5 * 6",
                "100 / 25"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("30"),
                new BigDecimal("15"),
                new BigDecimal("30"),
                new BigDecimal("4")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression '" + testExpressions.get(i) + "'. Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }
        System.out.println("All tests passed successfully.");
    }
}