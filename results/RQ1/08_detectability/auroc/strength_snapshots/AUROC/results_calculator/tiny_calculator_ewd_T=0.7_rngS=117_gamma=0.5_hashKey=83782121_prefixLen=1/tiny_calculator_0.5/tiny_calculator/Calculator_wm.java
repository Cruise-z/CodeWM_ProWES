package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes the input is well-formed and contains only numbers and operators
        String[] tokens = expression.split("(?<=\\D)|(?=\\D)");
        BigDecimal result = BigDecimal.ZERO;
        BigDecimal currentNumber = BigDecimal.ZERO;
        char operation = '+';

        for (String token : tokens) {
            if (token.matches("\\d+(\\.\\d+)?")) {
                currentNumber = new BigDecimal(token, MATH_CONTEXT);
            } else if (token.matches("[+\\-*/]")) {
                switch (operation) {
                    case '+':
                        result = result.add(currentNumber, MATH_CONTEXT);
                        break;
                    case '-':
                        result = result.subtract(currentNumber, MATH_CONTEXT);
                        break;
                    case '*':
                        result = result.multiply(currentNumber, MATH_CONTEXT);
                        break;
                    case '/':
                        if (currentNumber.compareTo(BigDecimal.ZERO) == 0) {
                            throw new ArithmeticException("Division by zero");
                        }
                        result = result.divide(currentNumber, MATH_CONTEXT);
                        break;
                }
                operation = token.charAt(0);
            }
        }

        // Final operation
        switch (operation) {
            case '+':
                result = result.add(currentNumber, MATH_CONTEXT);
                break;
            case '-':
                result = result.subtract(currentNumber, MATH_CONTEXT);
                break;
            case '*':
                result = result.multiply(currentNumber, MATH_CONTEXT);
                break;
            case '/':
                if (currentNumber.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                result = result.divide(currentNumber, MATH_CONTEXT);
                break;
        }

        return result;
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "1 + 2",
            "10 - 5",
            "3 * 4",
            "12 / 3",
            "10 + 20 - 5",
            "100 * 2 / 5",
            "15 / 3 + 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("3"),
            new BigDecimal("5"),
            new BigDecimal("12"),
            new BigDecimal("4"),
            new BigDecimal("25"),
            new BigDecimal("40"),
            new BigDecimal("10")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i));
                System.err.println("Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            try {
                BigDecimal result = calculator.calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}