package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition, subtraction, multiplication, division
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form of 'number operator number'");
        }

        BigDecimal leftOperand = new BigDecimal(tokens[0], MATH_CONTEXT);
        BigDecimal rightOperand = new BigDecimal(tokens[2], MATH_CONTEXT);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MATH_CONTEXT);
            case "-":
                return leftOperand.subtract(rightOperand, MATH_CONTEXT);
            case "*":
                return leftOperand.multiply(rightOperand, MATH_CONTEXT);
            case "/":
                if (rightOperand.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return leftOperand.divide(rightOperand, MATH_CONTEXT);
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length == 0) {
            System.out.println("Usage: java Calculator \"operand1 operator operand2\"");
            return;
        }
        try {
            BigDecimal result = calculate(args[0]);
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5",
                "10 / 0", // This should throw an exception
                "10 ^ 5"  // This should throw an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for expression '" + expression + "': " + result);
            } catch (Exception e) {
                System.out.println("Test failed for expression '" + expression + "': " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}