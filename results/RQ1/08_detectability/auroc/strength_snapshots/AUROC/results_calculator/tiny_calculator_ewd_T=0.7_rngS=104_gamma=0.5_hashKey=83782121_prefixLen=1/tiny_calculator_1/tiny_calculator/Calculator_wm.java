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

        // Example usage
        String expression = "3.14159 + 2.71828";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "': " + result);
    }

    /**
     * Evaluates a mathematical expression provided as a string.
     *
     * @param expression The mathematical expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        // Split the expression into parts
        String[] tokens = expression.split("\\s+");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Expression must be in the form 'operand1 operator operand2'");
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
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Runs a series of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5",
                "3.14159 + 2.71828",
                "100 / 0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("15"),
                new BigDecimal("5"),
                new BigDecimal("50"),
                new BigDecimal("2"),
                new BigDecimal("5.85987"),
                null // Expected to throw an exception
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            try {
                BigDecimal result = calculate(expression);
                if (result.compareTo(expectedResult) == 0) {
                    System.out.println("Test passed for expression: " + expression);
                } else {
                    System.out.println("Test failed for expression: " + expression +
                            ". Expected: " + expectedResult + ", but got: " + result);
                }
            } catch (ArithmeticException e) {
                if (expectedResult == null) {
                    System.out.println("Test passed for expression: " + expression + " (exception caught as expected)");
                } else {
                    System.out.println("Test failed for expression: " + expression + " (unexpected exception)");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Test failed for expression: " + expression + " (invalid argument)");
            }
        }
    }
}