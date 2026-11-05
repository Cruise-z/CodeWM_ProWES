package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition, subtraction, multiplication, and division
        // This method assumes the input expression is well-formed and contains two operands
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form: operand1 operator operand2");
        }

        BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return operand1.add(operand2, MATH_CONTEXT);
            case "-":
                return operand1.subtract(operand2, MATH_CONTEXT);
            case "*":
                return operand1.multiply(operand2, MATH_CONTEXT);
            case "/":
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new UnsupportedOperationException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculate(expression);
        System.out.println("Result: " + result);
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 1",
                "2 - 1",
                "3 * 2",
                "4 / 2",
                "5.5 + 4.5",
                "6.6 - 1.1",
                "7.7 * 2.2",
                "8.8 / 2.2"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("2"),
                new BigDecimal("1"),
                new BigDecimal("6"),
                new BigDecimal("2"),
                new BigDecimal("10"),
                new BigDecimal("5.5"),
                new BigDecimal("16.94"),
                new BigDecimal("4")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }
}