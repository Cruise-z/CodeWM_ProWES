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
            // Basic arithmetic operations
            String[] tokens = expression.split("\\s+");
            BigDecimal leftOperand = new BigDecimal(tokens[0], MATH_CONTEXT);
            String operator = tokens[1];
            BigDecimal rightOperand = new BigDecimal(tokens[2], MATH_CONTEXT);

            switch (operator) {
                case "+":
                    return leftOperand.add(rightOperand, MATH_CONTEXT);
                case "-":
                    return leftOperand.subtract(rightOperand, MATH_CONTEXT);
                case "*":
                    return leftOperand.multiply(rightOperand, MATH_CONTEXT);
                case "/":
                    return leftOperand.divide(rightOperand, MATH_CONTEXT);
                default:
                    throw new UnsupportedOperationException("Unsupported operator: " + operator);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new IllegalArgumentException("Invalid expression format", e);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "10 + 5",
            "10 - 5",
            "10 * 5",
            "10 / 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("15"),
            new BigDecimal("5"),
            new BigDecimal("50"),
            new BigDecimal("2")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                                   ". Expected: " + expectedResults.get(i) +
                                   ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            String expression = String.join(" ", args);
            try {
                BigDecimal result = calculator.calculate(expression);
                System.out.println("Result of expression '" + expression + "': " + result);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                System.err.println("Error calculating expression '" + expression + "': " + e.getMessage());
            }
        }
    }
}