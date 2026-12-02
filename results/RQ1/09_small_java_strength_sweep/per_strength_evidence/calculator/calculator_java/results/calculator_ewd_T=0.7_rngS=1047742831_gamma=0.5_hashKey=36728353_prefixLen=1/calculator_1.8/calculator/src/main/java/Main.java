import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

enum TokenType {
    NUMBER, OPERATOR, LPAREN, RPAREN
}

enum Operator {
    PLUS('+', 1, true),
    MINUS('-', 1, true),
    MULTIPLY('*', 2, true),
    DIVIDE('/', 2, true);

    private final char symbol;
    private final int precedence;
    private final boolean leftAssociative;

    Operator(char symbol, int precedence, boolean leftAssociative) {
        this.symbol = symbol;
        this.precedence = precedence;
        this.leftAssociative = leftAssociative;
    }

    char symbol() {
        return symbol;
    }

    int precedence() {
        return precedence;
    }

    boolean isLeftAssociative() {
        return leftAssociative;
    }

    static Operator fromSymbol(char symbol) {
        for (Operator op : Operator.values()) {
            if (op.symbol == symbol) {
                return op;
            }
        }
        throw new IllegalArgumentException("Invalid operator: " + symbol);
    }
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    Token(TokenType type, BigDecimal value, int pos) {
        this.type = type;
        this.value = value;
        this.op = null;
        this.pos = pos;
    }

    Token(TokenType type, Operator op, int pos) {
        this.type = type;
        this.value = null;
        this.op = op;
        this.pos = pos;
    }

    TokenType getType() {
        return type;
    }

    BigDecimal getValue() {
        return value;
    }

    Operator getOp() {
        return op;
    }

    int getPos() {
        return pos;
    }
}

public class Main {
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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);
            if (Character.isDigit(c) || c == '.') {
                sb.append(c);
            } else {
                if (sb.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), pos - sb.length()));
                    sb.setLength(0);
                }
                switch (c) {
                    case '+':
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, pos));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.fromSymbol(c), pos));
                        }
                        break;
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.fromSymbol(c), pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, pos));
                        break;
                    case ' ':
                        // Ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position " + pos + ": " + c);
                }
            }
            pos++;
        }

        if (sb.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), pos - sb.length()));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.getType() == TokenType.LPAREN || prev.getType() == TokenType.OPERATOR);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token top = operatorStack.peek();
                        if (top.getType() == TokenType.OPERATOR &&
                            ((top.getOp().isLeftAssociative() && top.getOp().precedence() <= token.getOp().precedence()) ||
                             (!top.getOp().isLeftAssociative() && top.getOp().precedence() < token.getOp().precedence()))) {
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().getType() != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.getPos());
                    }
                    operatorStack.pop(); // Remove the '('
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token top = operatorStack.pop();
            if (top.getType() == TokenType.LPAREN || top.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + top.getPos());
            }
            outputQueue.add(top);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid expression at position " + token.getPos());
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (token.getOp()) {
                    case PLUS:
                        stack.push(a.add(b));
                        break;
                    case MINUS:
                        stack.push(a.subtract(b));
                        break;
                    case MULTIPLY:
                        stack.push(a.multiply(b));
                        break;
                    case DIVIDE:
                        stack.push(divide(a, b));
                        break;
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type: " + token.getType() + " at position " + token.getPos());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}