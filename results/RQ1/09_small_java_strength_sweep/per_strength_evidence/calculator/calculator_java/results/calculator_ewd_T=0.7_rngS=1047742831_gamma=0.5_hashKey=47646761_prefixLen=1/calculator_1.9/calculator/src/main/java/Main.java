import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

enum TokenType {
    NUMBER,
    OPERATOR,
    LPAREN,
    RPAREN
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

    static Map<Character, Operator> OPERATOR_MAP = new EnumMap<>(Operator.class);

    static {
        for (Operator op : Operator.values()) {
            OPERATOR_MAP.put(op.symbol(), op);
        }
    }
}

class Token {
    final TokenType type;
    final BigDecimal value;
    final Operator op;
    final int pos;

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
}

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;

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
        // Deterministic demo: evaluate fixed expressions
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed for demo
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isWhitespace(c)) {
                pos++;
            } else if (Character.isDigit(c) || c == '.') {
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                BigDecimal value = new BigDecimal(input.substring(start, pos));
                tokens.add(new Token(TokenType.NUMBER, value, start));
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                Operator op = Operator.OPERATOR_MAP.get(c);
                if (op == null) {
                    throw new IllegalArgumentException("Invalid operator '" + c + "' at position " + pos);
                }
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos))) {
                    int start = pos;
                    pos++;
                    while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                        pos++;
                    }
                    BigDecimal value = new BigDecimal("-" + input.substring(start + 1, pos));
                    tokens.add(new Token(TokenType.NUMBER, value, start));
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, op, pos));
                    pos++;
                }
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, pos));
                pos++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' at position " + pos);
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty()) {
                    Token top = operatorStack.peek();
                    if ((top.type == TokenType.OPERATOR &&
                            ((top.op.precedence() > token.op.precedence()) ||
                                    (top.op.precedence() == token.op.precedence() && token.op.isLeftAssociative()))) ||
                            top.type == TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                boolean foundLParen = false;
                while (!operatorStack.isEmpty()) {
                    Token top = operatorStack.pop();
                    if (top.type == TokenType.LPAREN) {
                        foundLParen = true;
                        break;
                    }
                    outputQueue.add(top);
                }
                if (!foundLParen) {
                    throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                }
            }
        }

        while (!operatorStack.isEmpty()) {
            Token top = operatorStack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + top.pos);
            }
            outputQueue.add(top);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid expression");
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (token.op) {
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
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero");
                        }
                        stack.push(divide(a, b));
                        break;
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }
}