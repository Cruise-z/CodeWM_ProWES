package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();
        
        // Example usage
        String expression = "3.14 + 2.71";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result: " + result);
    }

    /**
     * Evaluates the given arithmetic expression and returns the result as a BigDecimal.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic operation.
     */
    public BigDecimal calculate(String expression) {
        // Simple implementation for demonstration purposes
        // Supports addition and subtraction only
        String[] tokens = expression.split("\\s+");
        BigDecimal result = BigDecimal.ZERO;

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            switch (token) {
                case "+":
                    if (i + 1 < tokens.length) {
                        result = result.add(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++;
                    }
                    break;
                case "-":
                    if (i + 1 < tokens.length) {
                        result = result.subtract(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++;
                    }
                    break;
                default:
                    result = new BigDecimal(token, MATH_CONTEXT);
                    break;
            }
        }
        return result;
    }

    /**
     * Runs a set of predefined tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "1.0 + 2.0",
            "5.5 - 3.2",
            "10.0 + 20.0 - 5.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("3.0"),
            new BigDecimal("2.3"),
            new BigDecimal("25.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 : "Test failed for expression: " + testExpressions.get(i);
        }
        System.out.println("All tests passed.");
    }
}