import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final Stack<BigDecimal> operandStack = new Stack<>();
    private static final Stack<Token> operatorStack = new Stack<>();
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Example deterministic evaluations
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        String numberBuffer = "";
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuffer += c;
            } else {
                if (!numberBuffer.isEmpty()) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer)));
                    numberBuffer = "";
                }
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.PLUS, i));
                        break;
                    case '-':
                        boolean unary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c);
                        if (unary) {
                            numberBuffer = "-";
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, i));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.MULTIPLY, i));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.DIVIDE, i));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, i));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, i));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (!numberBuffer.isEmpty()) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer)));
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.type != TokenType.OPERATOR) {
                            break;
                        }
                        if (((token.op.precedence <= o2.op.precedence &&
                                token.op.leftAssociative) ||
                                token.op.precedence < o2.op.precedence)) {
                            outputQueue.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.pop();
                        if (o2.type == TokenType.LPAREN) {
                            break;
                        } else if (o2.type != TokenType.OPERATOR) {
                            throw new IllegalArgumentException("Mismatched parentheses found");
                        } else {
                            outputQueue.add(o2);
                        }
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses found");
                    }
                    // Check for functions here if needed
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses found");
            }
            outputQueue.add(o2);
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operandStack.push(token.value);
                    break;
                case OPERATOR:
                    if (operandStack.size() < 2) {
                        throw new IllegalArgumentException("Invalid expression at position " + token.pos);
                    }
                    BigDecimal b = operandStack.pop();
                    BigDecimal a = operandStack.pop();
                    switch (token.op) {
                        case PLUS:
                            operandStack.push(a.add(b));
                            break;
                        case MINUS:
                            operandStack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            operandStack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            operandStack.push(divide(a, b));
                            break;
                    }
                    break;
            }
        }
        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression syntax");
        }
        return operandStack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }

    static class Token {
        final TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = -1;
        }

        Token(TokenType type, Operator op, int pos) {
            this.type = type;
            this.value = null;
            this.op = op;
            this.pos = pos;
        }

        Token(TokenType type, int pos) {
            this.type = type;
            this.value = null;
            this.op = null;
            this.pos = pos;
        }
    }
}