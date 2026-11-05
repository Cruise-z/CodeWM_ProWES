package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10, RoundingMode.HALF_UP);

    public BigDecimal calculate(String expression) {
        // Basic validation and trimming of the input expression
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }
        expression = expression.trim();

        // Split the expression into parts
        String[] tokens = expression.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form: operand1 operator operand2");
        }

        BigDecimal operand1;
        BigDecimal operand2;
        String operator;

        try {
            operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
            operator = tokens[1];
            operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Operands must be valid numbers.", e);
        }

        // Perform the operation
        return switch (operator) {
            case "+" -> operand1.add(operand2, MATH_CONTEXT);
            case "-" -> operand1.subtract(operand2, MATH_CONTEXT);
            case "*" -> operand1.multiply(operand2, MATH_CONTEXT);
            case "/" -> {
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                yield operand1.divide(operand2, MATH_CONTEXT);
            }
            default -> throw new IllegalArgumentException("Unsupported operator: " + operator);
        };
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = String.join(" ", args);
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.234 + 2.345",
                "5.678 - 3.210",
                "9.876 * 0.123",
                "4.000 / 2.000",
                "10 / 0"  // This should cause an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test expression: " + expression + " => Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Test expression: " + expression + " => Error: " + e.getMessage());
            }
        }
    }
}