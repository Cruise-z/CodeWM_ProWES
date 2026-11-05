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
        }
    }

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Basic arithmetic operations
            if (expression.contains("+")) {
                return performOperation(expression, "+", BigDecimal::add);
            } else if (expression.contains("-")) {
                return performOperation(expression, "-", BigDecimal::subtract);
            } else if (expression.contains("*")) {
                return performOperation(expression, "*", BigDecimal::multiply);
            } else if (expression.contains("/")) {
                return performOperation(expression, "/", (a, b) -> a.divide(b, MATH_CONTEXT));
            } else {
                return new BigDecimal(expression, MATH_CONTEXT);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Error during calculation: " + expression + ". " + e.getMessage());
        }
    }

    private BigDecimal performOperation(String expression, String operator, BiOperation operation) {
        String[] parts = expression.split(operator);
        if (parts.length != 2) {
            throw new IllegalArgumentException("Invalid expression format: " + expression);
        }
        BigDecimal operand1 = new BigDecimal(parts[0].trim(), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(parts[1].trim(), MATH_CONTEXT);
        return operation.apply(operand1, operand2);
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "12.34 + 56.78",
                "100 - 45.67",
                "3.14 * 2",
                "100 / 3",
                "123.456"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("69.12"),
                new BigDecimal("54.33"),
                new BigDecimal("6.28"),
                new BigDecimal("33.333333333333333333333333333333333333"),
                new BigDecimal("123.456")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
            System.out.println("Test passed for expression: " + testExpressions.get(i) + " = " + result);
        }
    }

    @FunctionalInterface
    private interface BiOperation {
        BigDecimal apply(BigDecimal a, BigDecimal b);
    }
}