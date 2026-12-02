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
}

class Token {
    final TokenType type;
    final BigDecimal value;
    final Operator op;
    final int pos;

    Token(TokenType type, BigDecimal value, Operator op, int pos) {
        this.type = type;
        this.value = value;
        this.op = op;
        this.pos = pos;
    }
}

class Main {
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());
    private static final Map<Character, Operator> OPERATOR_MAP = new EnumMap<>(Operator.class);

    static {
        for (Operator operator : Operator.values()) {
            OPERATOR_MAP.put(operator.symbol(), operator);
        }
    }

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

    public static void main(String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                BigDecimal value = new BigDecimal(input.substring(start, pos));
                tokens.add(new Token(TokenType.NUMBER, value, null, start));
            } else if (OPERATOR_MAP.containsKey(currentChar)) {
                Operator operator = OPERATOR_MAP.get(currentChar);
                boolean unary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar);
                if (unary) {
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, null, operator, pos));
                }
                pos++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character at position " + pos + ": " + currentChar);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!operators.isEmpty()) {
                    Token top = operators.peek();
                    if (top.type != TokenType.OPERATOR || ((top.op.precedence() < token.op.precedence()) ||
                            (top.op.precedence() == token.op.precedence() && token.op.isLeftAssociative()))) {
                        break;
                    }
                    output.add(operators.pop());
                }
                operators.push(token);
            } else if (token.type == TokenType.LPAREN) {
                operators.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!operators.isEmpty()) {
                    Token top = operators.pop();
                    if (top.type == TokenType.LPAREN) {
                        break;
                    }
                    output.add(top);
                }
                if (operators.isEmpty() || operators.pop().type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                }
            }
        }

        while (!operators.isEmpty()) {
            Token top = operators.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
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
                            throw new IllegalArgumentException("Division by zero at position " + token.pos);
                        }
                        stack.push(divide(a, b));
                        break;
                }
            }
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}