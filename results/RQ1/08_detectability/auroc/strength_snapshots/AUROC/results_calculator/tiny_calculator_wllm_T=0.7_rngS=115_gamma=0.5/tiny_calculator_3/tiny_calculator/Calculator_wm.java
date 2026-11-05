package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple parser for basic arithmetic operations: +, -, *, /
        String[] tokens = expression.split("\\s+");
        List<String> tokenList = Arrays.asList(tokens);

        if (tokenList.size() != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'number1 operator number2'");
        }

        BigDecimal num1 = new BigDecimal(tokenList.get(0), MATH_CONTEXT);
        String operator = tokenList.get(1);
        BigDecimal num2 = new BigDecimal(tokenList.get(2), MATH_CONTEXT);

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
        // Example usage
        String expression = "3.14159 * 2";
        BigDecimal result = calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 2",
                "5 - 3",
                "4 * 2",
                "8 / 2",
                "3.14159 * 2",
                "10 / 0" // This should throw an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Test passed for expression '" + expression + "'. Result: " + result);
            } catch (Exception e) {
                System.err.println("Test failed for expression '" + expression + "'. Error: " + e.getMessage());
            }
        }
    }
}