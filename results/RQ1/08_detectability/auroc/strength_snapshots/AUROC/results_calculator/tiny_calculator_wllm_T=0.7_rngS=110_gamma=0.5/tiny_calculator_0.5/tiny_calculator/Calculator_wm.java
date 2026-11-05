package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes that the input is well-formed and consists of two operands and one operator.
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'operand1 operator operand2'");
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
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length == 1) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"operand1 operator operand2\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 20",
                "30 - 15",
                "5 * 6",
                "100 / 2",
                "123.45 + 67.89",
                "100 / 0"  // This should cause an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for '" + expression + "': " + result);
            } catch (Exception e) {
                System.out.println("Test failed for '" + expression + "': " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new Calculator().main(args);
    }
}