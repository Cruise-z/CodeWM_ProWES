package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition, subtraction, multiplication, and division
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form: 'operand1 operator operand2'");
        }

        BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
        String operator = tokens[1];
        BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);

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
                throw new UnsupportedOperationException("Unsupported operation: " + operator);
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5",
                "2.5 + 2.5",
                "2.5 - 2.5",
                "2.5 * 2.5",
                "2.5 / 2.5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("15"),
                new BigDecimal("5"),
                new BigDecimal("50"),
                new BigDecimal("2"),
                new BigDecimal("5"),
                new BigDecimal("0"),
                new BigDecimal("6.25"),
                new BigDecimal("1")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }
        System.out.println("All tests passed successfully.");
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            String expression = String.join(" ", args);
            try {
                BigDecimal result = calculator.calculate(expression);
                System.out.println("Result: " + result);
            } catch (IllegalArgumentException | UnsupportedOperationException | ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}