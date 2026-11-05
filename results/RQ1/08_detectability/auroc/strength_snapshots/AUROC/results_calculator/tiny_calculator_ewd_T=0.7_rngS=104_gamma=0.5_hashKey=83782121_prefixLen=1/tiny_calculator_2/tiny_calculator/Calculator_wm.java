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

    /**
     * Calculates the result of a given arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression.
     */
    public BigDecimal calculate(String expression) {
        // Basic implementation for demonstration purposes
        // Supports addition, subtraction, multiplication, and division
        String[] tokens = expression.split(" ");
        BigDecimal result = BigDecimal.ZERO;

        if (tokens.length < 3) {
            throw new IllegalArgumentException("Invalid expression");
        }

        try {
            result = new BigDecimal(tokens[0], MATH_CONTEXT);
            for (int i = 1; i < tokens.length - 1; i += 2) {
                String operator = tokens[i];
                BigDecimal operand = new BigDecimal(tokens[i + 1], MATH_CONTEXT);

                switch (operator) {
                    case "+":
                        result = result.add(operand, MATH_CONTEXT);
                        break;
                    case "-":
                        result = result.subtract(operand, MATH_CONTEXT);
                        break;
                    case "*":
                        result = result.multiply(operand, MATH_CONTEXT);
                        break;
                    case "/":
                        result = result.divide(operand, MATH_CONTEXT);
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported operator: " + operator);
                }
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }

        return result;
    }

    /**
     * Runs a suite of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5",
                "10 + 5 - 3",
                "10 * 5 / 2",
                "10 + 5 * 2",
                "10 / 5 + 3"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                BigDecimal.valueOf(15),
                BigDecimal.valueOf(5),
                BigDecimal.valueOf(50),
                BigDecimal.valueOf(2),
                BigDecimal.valueOf(12),
                BigDecimal.valueOf(25),
                BigDecimal.valueOf(20),
                BigDecimal.valueOf(5)
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            }
        }

        System.out.println("All self-tests passed successfully.");
    }
}