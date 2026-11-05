package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Pattern;

public class Calculator {

    // Regular expression to match valid arithmetic expressions
    private static final Pattern VALID_EXPRESSION_PATTERN = Pattern.compile("^[\\d+\\-*/(). ]+$");

    public BigDecimal calculate(String expression) {
        // Validate the input expression
        if (!VALID_EXPRESSION_PATTERN.matcher(expression).matches()) {
            throw new IllegalArgumentException("Invalid characters in expression");
        }

        // Replace spaces and evaluate the expression
        String cleanedExpression = expression.replaceAll("\\s+", "");

        try {
            return evaluateExpression(cleanedExpression);
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Error evaluating expression: " + e.getMessage());
        }
    }

    private BigDecimal evaluateExpression(String expression) {
        // Simple stack-based evaluation for basic arithmetic operations
        // This method assumes that the input is a valid expression without parentheses
        // For simplicity, this implementation does not handle parentheses or operator precedence correctly
        // A more robust solution would require a proper parser or shunting-yard algorithm

        String[] tokens = expression.split("(?<=\\D)|(?=\\D)");
        BigDecimal result = BigDecimal.ZERO;
        char lastOperator = '+';

        for (String token : tokens) {
            if (token.matches("\\d+(\\.\\d+)?")) {
                BigDecimal number = new BigDecimal(token);
                switch (lastOperator) {
                    case '+':
                        result = result.add(number);
                        break;
                    case '-':
                        result = result.subtract(number);
                        break;
                    case '*':
                        result = result.multiply(number);
                        break;
                    case '/':
                        result = number.signum() == 0 ? BigDecimal.ZERO : result.divide(number, 10, RoundingMode.HALF_UP);
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid operator: " + lastOperator);
                }
            } else if (token.matches("[+\\-*/]")) {
                lastOperator = token.charAt(0);
            }
        }

        return result;
    }

    public void main(String[] args) {
        // Run self-tests
        selfTest();

        // Example usage
        String expression = "3.5 + 2 * (4 - 1)";
        System.out.println("Result of expression '" + expression + "': " + calculate(expression));
    }

    public void selfTest() {
        // Define test cases
        String[][] testCases = {
                {"3 + 4", "7"},
                {"10 - 2", "8"},
                {"5 * 6", "30"},
                {"20 / 4", "5"},
                {"3.5 + 2 * (4 - 1)", "11.5"},
                {"(2 + 3) * 4", "20"},
                {"10 / 3", "3.3333333333"},
                {"1 + 2 * 3 / 4", "2.25"},
                {"10 % 3", "1"}
        };

        // Execute test cases
        for (String[] testCase : testCases) {
            String expression = testCase[0];
            BigDecimal expected = new BigDecimal(testCase[1]);
            BigDecimal result = calculate(expression);

            if (result.compareTo(expected) != 0) {
                System.err.println("Test failed for expression '" + expression + "'. Expected: " + expected + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression '" + expression + "'. Result: " + result);
            }
        }
    }
}