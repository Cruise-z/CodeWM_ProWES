package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Simple implementation for basic arithmetic operations: +, -, *, /
        // This method assumes the input is well-formed and does not handle complex expressions or parentheses.
        String[] tokens = expression.split(" ");
        List<BigDecimal> numbers = new ArrayList<>();
        List<Character> operators = new ArrayList<>();

        for (String token : tokens) {
            if (isNumeric(token)) {
                numbers.add(new BigDecimal(token, MATH_CONTEXT));
            } else if (isOperator(token)) {
                operators.add(token.charAt(0));
            }
        }

        if (numbers.size() != operators.size() + 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        BigDecimal result = numbers.get(0);
        for (int i = 0; i < operators.size(); i++) {
            char operator = operators.get(i);
            BigDecimal nextNumber = numbers.get(i + 1);

            switch (operator) {
                case '+':
                    result = result.add(nextNumber, MATH_CONTEXT);
                    break;
                case '-':
                    result = result.subtract(nextNumber, MATH_CONTEXT);
                    break;
                case '*':
                    result = result.multiply(nextNumber, MATH_CONTEXT);
                    break;
                case '/':
                    if (nextNumber.compareTo(BigDecimal.ZERO) == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    result = result.divide(nextNumber, MATH_CONTEXT);
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported operator: " + operator);
            }
        }

        return result;
    }

    private boolean isNumeric(String str) {
        try {
            new BigDecimal(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isOperator(String str) {
        return str.length() == 1 && "+-*/".indexOf(str.charAt(0)) != -1;
    }

    public void selfTest() {
        // Simple test cases to validate the calculator functionality
        List<String> testExpressions = new ArrayList<>();
        testExpressions.add("10 20 +");
        testExpressions.add("30 15 -");
        testExpressions.add("5 4 *");
        testExpressions.add("20 4 /");

        List<BigDecimal> expectedResults = new ArrayList<>();
        expectedResults.add(new BigDecimal("30"));
        expectedResults.add(new BigDecimal("15"));
        expectedResults.add(new BigDecimal("20"));
        expectedResults.add(new BigDecimal("5"));

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            if (!result.equals(expectedResults.get(i))) {
                System.err.println("Test failed for expression: " + testExpressions.get(i) +
                                   ". Expected: " + expectedResults.get(i) + ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + testExpressions.get(i));
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "10 20 +";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "': " + result);
    }
}