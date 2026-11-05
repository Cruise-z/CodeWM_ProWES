package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Basic implementation for addition, subtraction, multiplication, and division
            String[] tokens = expression.split(" ");
            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format");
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
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        }
    }

    public void main(String[] args) {
        selfTest();

        if (args.length != 1) {
            System.out.println("Usage: java Calculator \"<operand1> <operator> <operand2>\"");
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
                "1.23 + 4.56",
                "10.0 - 5.5",
                "3.33 * 2.22",
                "10.0 / 2.0",
                "100.0 / 0.0" // This should cause an error
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for expression '" + expression + "': Result = " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Test failed for expression '" + expression + "': Error = " + e.getMessage());
            }
        }
    }
}