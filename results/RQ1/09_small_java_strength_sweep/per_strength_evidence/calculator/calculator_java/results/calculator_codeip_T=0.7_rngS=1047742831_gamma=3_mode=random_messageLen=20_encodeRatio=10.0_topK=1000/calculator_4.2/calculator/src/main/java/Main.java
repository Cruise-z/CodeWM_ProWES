
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    // Public API methods
    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    // Runtime entry point
    public static void main(String[] args) {
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
        } catch (IllegalArgumentException e) {
            // Handle potential illegal argument exception
            e.printStackTrace();
        }
    }

    // Helper methods for tokenization, shunting-yard parser, RPN evaluation
    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                number.append(ch);
                continue;
            }

            if (number.length() > 0) {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString())));
                number.setLength(0);
            }

            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                tokens.add(createOperatorToken(ch, i));
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null));
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null));
            } else if (!Character.isWhitespace(ch)) {
                throw new IllegalArgumentException("Invalid character at position: " + i);
            }
        }

        if (number.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString())));
        }

        return tokens;
    }

    private static Operator createOperatorToken(char symbol, int pos) {
        switch (symbol) {
            case '+':
                return new Operator(symbol, OperatorType.PLUS, OperatorType.PlusPrecedence(), true);
            case '-':
                return new Operator(symbol, OperatorType.MINUS, OperatorType.MinusPrecedence(), true);
            case '*':
                return new Operator(symbol, OperatorType.MULTIPLY, OperatorType.MultiplyPrecedence(), true);
            case '/':
                return new Operator(symbol, OperatorType.DIVIDE, OperatorType.DividePrecedence(), true);
            default:
                throw new IllegalArgumentException("Invalid operator at position: " + pos);
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Deque<Token> stack = new ArrayDeque<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && top(stack).type != TokenType.LPAREN &&
                       ((top(stack).op.leftAssociative && top(stack).op.precedence >= token.op.precedence) ||
                        (!top(stack).op.leftAssociative && top(stack).op.precedence > token.op.precedence))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && top(stack).type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty() || top(stack).type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses in expression.");
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            if (top(stack).type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses in expression.");
            }
            output.add(stack.pop());
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Deque<BigDecimal> stack = new ArrayDeque<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal b = popWithValidation(stack, token);
                BigDecimal a;
                if (isUnaryMinus(rpn, token)) {
                    stack.push(a.negate());
                } else {
                    BigDecimal a1 = popWithValidation(stack, token);
                    stack.push(token.op.apply(a1, b));
                }
            }
        }

        return !stack.isEmpty() ? stack.pop() : BigDecimal.ZERO;
    }

    private static BigDecimal popWithValidation(Deque<BigDecimal> stack, Token token) {
        try {
            return stack.pop();
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("Invalid expression: Missing operands before operator '" + token.op.symbol + "'.");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.equals(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Division by zero.");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(List<Token> rpn, Token currentToken) {
        return !rpn.isEmpty() && rpn.get(rpn.indexOf(currentToken) - 1).type != TokenType.NUMBER &&
               (rpn.get(rpn.indexOf(currentToken) - 1).type != TokenType.RPAREN ||
                currentToken.equals(rpn.get(0)));
    }

    // Helper data types and enumerations
    private enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = -1;
        }

        Token(Token token, Operator op, int pos) {
            this.type = token.type;
            this.value = token.value;
            this.op = op;
            this.pos = pos;
        }
    }

    private static class Operator {
        char symbol;
        OperatorType operator;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, OperatorType operator, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.operator = operator;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        BigDecimal apply(BigDecimal left, BigDecimal right) {
            if (this.operator == null) {
                return right;
            }
            if (this.operator == OperatorType.PLUS) {
                return left.add(right);
            }
            if (this.operator == OperatorType.MINUS) {
                return left.subtract(right);
            }
            if (this.operator == OperatorType.MULTIPLY) {
                return left.multiply(right);
            }
            if (this.operator == OperatorType.DIVIDE) {
                return divide(left, right);
            }
            throw new UnsupportedOperationException("Unkknown operator.");
        }
    }

    private static OperatorType top(Deque<Token> stack) {
        return stack.peek().op.operator;
    }

    private enum OperatorType {
        PLUS("add", 2),
        MINUS("subtract", 2),
        MULTIPLY("multiply", 3),
        DIVIDE("divide", 3);

        private static final int PlusPrecedence() {return PLUS.precedence;}
        private static final int MinusPrecedence() {return MINUS.precedence;}
        private static final int MultiplyPrecedence() {return MULTIPLY.precedence;}
        private static final int DividePrecedence() {return DIVIDE.precedence;}

        private String operationName;
        private int precedence;

        OperatorType(String operationName, int precedence) {
            this.operationName = operationName;
            this.precedence = precedence;
        }
    }
}