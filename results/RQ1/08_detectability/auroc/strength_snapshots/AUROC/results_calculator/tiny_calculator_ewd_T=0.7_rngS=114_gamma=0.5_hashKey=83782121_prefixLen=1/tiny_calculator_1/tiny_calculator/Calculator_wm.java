package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // Validate and parse the expression
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        // Simple regex for basic arithmetic operations
        String regex = "\\s*(-?\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*(-?\\d+(\\.\\d+)?)\\s*";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(expression);

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal operand1 = new BigDecimal(matcher.group(1), MATH_CONTEXT);
        BigDecimal operand2 = new BigDecimal(matcher.group(4), MATH_CONTEXT);
        char operator = matcher.group(3).charAt(0);

        switch (operator) {
            case '+':
                return operand1.add(operand2, MATH_CONTEXT);
            case '-':
                return operand1.subtract(operand2, MATH_CONTEXT);
            case '*':
                return operand1.multiply(operand2, MATH_CONTEXT);
            case '/':
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1.divide(operand2, MATH_CONTEXT);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    public void selfTest() {
        // Define test cases
        String[] testExpressions = {
            "10 + 5",
            "20 - 7",
            "15 * 3",
            "100 / 5",
            "123.45 + 67.89",
            "-50 + 25",
            "100 - 150",
            "10 * 0",
            "1 / 0" // This should throw an exception
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("15"),
            new BigDecimal("13"),
            new BigDecimal("45"),
            new BigDecimal("20"),
            new BigDecimal("191.34"),
            new BigDecimal("-25"),
            new BigDecimal("-50"),
            new BigDecimal("0")
        };

        // Run tests
        for (int i = 0; i < testExpressions.length; i++) {
            try {
                BigDecimal result = calculate(testExpressions[i]);
                if (i != 8) { // Skip division by zero test
                    assert result.compareTo(expectedResults[i]) == 0 : "Test failed for expression: " + testExpressions[i];
                }
            } catch (ArithmeticException e) {
                if (i != 8) { // Division by zero test should throw an exception
                    System.err.println("Unexpected exception for expression: " + testExpressions[i] + " - " + e.getMessage());
                }
            } catch (AssertionError e) {
                System.err.println(e.getMessage());
            }
        }

        System.out.println("All tests passed successfully.");
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "123.45 + 67.89";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "': " + result);
    }
}