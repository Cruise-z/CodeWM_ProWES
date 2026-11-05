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

        if (args.length > 0) {
            String expression = String.join(" ", args);
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        } else {
            System.out.println("Usage: java Calculator <expression>");
        }
    }

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Simple parsing and evaluation for demonstration purposes
            String[] tokens = expression.split("\\s+");
            List<String> tokenList = Arrays.asList(tokens);

            if (tokenList.size() != 3) {
                throw new IllegalArgumentException("Invalid expression format. Expected: operand1 operator operand2");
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
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        }
    }

    public void selfTest() {
        try {
            assert calculate("10 + 5").compareTo(new BigDecimal("15")) == 0 : "Test failed for addition";
            assert calculate("10 - 5").compareTo(new BigDecimal("5")) == 0 : "Test failed for subtraction";
            assert calculate("10 * 5").compareTo(new BigDecimal("50")) == 0 : "Test failed for multiplication";
            assert calculate("10 / 5").compareTo(new BigDecimal("2")) == 0 : "Test failed for division";

            System.out.println("All self-tests passed.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
        } catch (Exception e) {
            System.err.println("An error occurred during self-tests: " + e.getMessage());
        }
    }
}