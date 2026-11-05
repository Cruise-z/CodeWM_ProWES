package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10); // Default precision

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Split the expression into parts
        String[] tokens = expression.split("\\s+");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() != 3) {
            throw new IllegalArgumentException("Expression must be in the form of 'operand1 operator operand2'");
        }

        BigDecimal operand1;
        BigDecimal operand2;
        String operator;

        try {
            operand1 = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
            operator = tokenList.get(1);
            operand2 = new BigDecimal(tokenList.get(2), MATH_CONTEXT);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Operands must be valid numbers", e);
        }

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
        if (args.length == 0) {
            System.out.println("Usage: java Calculator \"operand1 operator operand2\"");
            return;
        }
        String expression = args[0];
        try {
            BigDecimal result = calculate(expression);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 5",
            "10 - 5",
            "10 * 5",
            "10 / 5",
            "3.5 + 2.5",
            "3.5 - 2.5",
            "3.5 * 2.5",
            "3.5 / 2.5"
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for '" + expression + "': " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Test failed for '" + expression + "': " + e.getMessage());
            }
        }
    }
}