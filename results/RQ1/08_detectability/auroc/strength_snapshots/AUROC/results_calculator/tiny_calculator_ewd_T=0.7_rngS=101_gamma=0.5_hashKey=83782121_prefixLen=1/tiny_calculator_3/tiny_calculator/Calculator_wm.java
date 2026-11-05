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
            // Basic arithmetic operations using BigDecimal
            // This example supports addition, subtraction, multiplication, and division
            String[] tokens = expression.split("\\s+");
            List<String> validOperators = Arrays.asList("+", "-", "*", "/");

            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format. Use: number operator number");
            }

            BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
            BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
            String operator = tokens[1];

            if (!validOperators.contains(operator)) {
                throw new IllegalArgumentException("Unsupported operator. Use: +, -, *, /");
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
                    throw new IllegalArgumentException("Invalid operator");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }
    }

    public void main(String[] args) {
        selfTest();
        
        if (args.length != 1) {
            System.out.println("Usage: java Calculator \"number operator number\"");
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
            "10 / 0", // Should throw an exception
            "10 + invalid", // Should throw an exception
            "invalid + 5" // Should throw an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for expression '" + expression + "': Result = " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Test failed for expression '" + expression + "': Error = " + e.getMessage());
            }
        }
    }
}