package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Trim the input expression
        expression = expression.trim();

        // Regular expression for matching numbers and operators
        String regex = "(\\d+(\\.\\d*)?)|([+\\-*/])";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(expression);

        // Use a stack to handle the operations
        java.util.Stack<BigDecimal> values = new java.util.Stack<>();
        java.util.Stack<Character> operators = new java.util.Stack<>();

        while (matcher.find()) {
            String token = matcher.group();
            if (isNumber(token)) {
                values.push(new BigDecimal(token, MATH_CONTEXT));
            } else if (isOperator(token.charAt(0))) {
                while (!operators.isEmpty() && hasPrecedence(token.charAt(0), operators.peek())) {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                operators.push(token.charAt(0));
            }
        }

        // Apply remaining operations in the stack
        while (!operators.isEmpty()) {
            values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
        }

        return values.pop();
    }

    private boolean isNumber(String token) {
        try {
            new BigDecimal(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private boolean hasPrecedence(char op1, char op2) {
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) {
            return false;
        }
        return true;
    }

    private BigDecimal applyOperation(char operator, BigDecimal b, BigDecimal a) {
        switch (operator) {
            case '+':
                return a.add(b, MATH_CONTEXT);
            case '-':
                return a.subtract(b, MATH_CONTEXT);
            case '*':
                return a.multiply(b, MATH_CONTEXT);
            case '/':
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return a.divide(b, MATH_CONTEXT);
        }
        return BigDecimal.ZERO;
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = args[0];
            System.out.println("Result: " + calculate(expression));
        }
    }

    public void selfTest() {
        // Define test cases
        String[] testExpressions = {
            "3 + 5",
            "10 - 2",
            "4 * 6",
            "20 / 4",
            "3 + 5 * 2",
            "8 / 4 - 2",
            "3 + 5 * (2 - 8)"
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("8"),
            new BigDecimal("8"),
            new BigDecimal("24"),
            new BigDecimal("5"),
            new BigDecimal("13"),
            new BigDecimal("0"),
            new BigDecimal("-17")
        };

        // Run tests
        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) == 0) {
                System.out.println("Test " + (i + 1) + " passed.");
            } else {
                System.out.println("Test " + (i + 1) + " failed. Expected: " + expectedResults[i] + ", but got: " + result);
            }
        }
    }
}