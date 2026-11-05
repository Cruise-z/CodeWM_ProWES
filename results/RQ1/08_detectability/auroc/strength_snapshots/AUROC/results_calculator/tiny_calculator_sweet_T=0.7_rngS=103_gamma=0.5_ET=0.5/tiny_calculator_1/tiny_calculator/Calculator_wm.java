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
            throw new IllegalArgumentException("Expression must be in the form of 'number1 operator number2'");
        }

        BigDecimal num1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        BigDecimal num2 = new BigDecimal(tokens[2], MATH_CONTEXT);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return num1.add(num2, MATH_CONTEXT);
            case "-":
                return num1.subtract(num2, MATH_CONTEXT);
            case "*":
                return num1.multiply(num2, MATH_CONTEXT);
            case "/":
                if (num2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return num1.divide(num2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"number1 operator number2\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5",
                "10 / 0", // This should throw an exception
                "10 & 5"  // This should throw an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for expression '" + expression + "': " + result);
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Test failed for expression '" + expression + "': " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new Calculator().main(args);
    }
}