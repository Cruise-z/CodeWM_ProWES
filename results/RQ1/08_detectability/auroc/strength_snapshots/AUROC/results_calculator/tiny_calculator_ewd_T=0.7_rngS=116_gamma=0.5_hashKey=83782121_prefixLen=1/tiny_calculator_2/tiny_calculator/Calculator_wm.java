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
        System.out.println("Result of '" + expression + "' is: " + result);
    }

    /**
     * Calculates the result of a given arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression as a BigDecimal.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Split the expression into operands and operators
            String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
            List<String> tokenList = Arrays.asList(tokens);

            BigDecimal leftOperand = BigDecimal.ZERO;
            BigDecimal rightOperand = BigDecimal.ZERO;
            char operator = '+';

            for (String token : tokenList) {
                token = token.trim();
                if (token.isEmpty()) {
                    continue;
                }

                if (isOperator(token)) {
                    operator = token.charAt(0);
                } else {
                    rightOperand = new BigDecimal(token, MATH_CONTEXT);
                    switch (operator) {
                        case '+':
                            leftOperand = leftOperand.add(rightOperand, MATH_CONTEXT);
                            break;
                        case '-':
                            leftOperand = leftOperand.subtract(rightOperand, MATH_CONTEXT);
                            break;
                        case '*':
                            leftOperand = leftOperand.multiply(rightOperand, MATH_CONTEXT);
                            break;
                        case '/':
                            if (rightOperand.compareTo(BigDecimal.ZERO) == 0) {
                                throw new ArithmeticException("Division by zero");
                            }
                            leftOperand = leftOperand.divide(rightOperand, MATH_CONTEXT);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid operator: " + operator);
                    }
                }
            }
            return leftOperand;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression: " + expression, e);
        }
    }

    /**
     * Runs a set of self-tests to validate the functionality of the calculate method.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1 + 1",
                "10 - 5",
                "3 * 7",
                "20 / 4",
                "3.14159 + 2.71828",
                "100 * 0.01",
                "5 - 10",
                "0 / 1",
                "1 / 0" // This should throw an exception
        );

        for (String expression : testExpressions) {
            try {
                BigDecimal result = calculate(expression);
                System.out.println("Self-test passed for '" + expression + "': " + result);
            } catch (ArithmeticException | IllegalArgumentException e) {
                System.err.println("Self-test failed for '" + expression + "': " + e.getMessage());
            }
        }
    }

    /**
     * Checks if a string is an arithmetic operator.
     *
     * @param str The string to check.
     * @return true if the string is an operator, false otherwise.
     */
    private boolean isOperator(String str) {
        return str.length() == 1 && "+-*/".indexOf(str.charAt(0)) != -1;
    }
}