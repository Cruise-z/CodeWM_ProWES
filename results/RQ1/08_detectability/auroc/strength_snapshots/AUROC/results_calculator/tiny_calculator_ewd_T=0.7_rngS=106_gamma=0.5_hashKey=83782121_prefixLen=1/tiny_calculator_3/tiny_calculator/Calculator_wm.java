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
            if (expression.contains("+")) {
                String[] parts = expression.split("\\+");
                return add(parts);
            } else if (expression.contains("-")) {
                String[] parts = expression.split("-");
                return subtract(parts);
            } else if (expression.contains("*")) {
                String[] parts = expression.split("\\*");
                return multiply(parts);
            } else if (expression.contains("/")) {
                String[] parts = expression.split("/");
                return divide(parts);
            } else {
                return new BigDecimal(expression, MATH_CONTEXT);
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Error during calculation: " + expression + ". " + e.getMessage());
        }
    }

    private BigDecimal add(String[] parts) {
        BigDecimal result = BigDecimal.ZERO;
        for (String part : parts) {
            result = result.add(new BigDecimal(part.trim(), MATH_CONTEXT));
        }
        return result;
    }

    private BigDecimal subtract(String[] parts) {
        if (parts.length < 2) {
            throw new IllegalArgumentException("Subtraction requires at least two operands");
        }
        BigDecimal result = new BigDecimal(parts[0].trim(), MATH_CONTEXT);
        for (int i = 1; i < parts.length; i++) {
            result = result.subtract(new BigDecimal(parts[i].trim(), MATH_CONTEXT));
        }
        return result;
    }

    private BigDecimal multiply(String[] parts) {
        BigDecimal result = BigDecimal.ONE;
        for (String part : parts) {
            result = result.multiply(new BigDecimal(part.trim(), MATH_CONTEXT));
        }
        return result;
    }

    private BigDecimal divide(String[] parts) {
        if (parts.length != 2) {
            throw new IllegalArgumentException("Division requires exactly two operands");
        }
        BigDecimal dividend = new BigDecimal(parts[0].trim(), MATH_CONTEXT);
        BigDecimal divisor = new BigDecimal(parts[1].trim(), MATH_CONTEXT);
        if (divisor.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return dividend.divide(divisor, MATH_CONTEXT);
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "123.456 + 789.012",
                "1000 - 123.456",
                "56 * 78.9",
                "1000 / 5",
                "123.456"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("912.468"),
                new BigDecimal("876.544"),
                new BigDecimal("4400.4"),
                new BigDecimal("200"),
                new BigDecimal("123.456")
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
            String expression = String.join(" ", args);
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        }
    }
}