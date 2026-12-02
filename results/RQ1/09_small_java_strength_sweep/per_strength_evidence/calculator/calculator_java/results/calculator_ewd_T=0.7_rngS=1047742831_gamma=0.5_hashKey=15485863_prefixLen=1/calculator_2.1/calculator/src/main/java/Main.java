import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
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
        // Deterministic demo: Evaluate a fixed expression
        evaluate("2+3*4");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder buffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                buffer.append(ch);
            } else {
                if (buffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos - buffer.length()));
                    buffer.setLength(0);
                }
                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos - 1))) {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, null, pos));
                        }
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, pos));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                }
            }
            pos++;
        }

        if (buffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos - buffer.length()));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        List<Token> stack = new ArrayList<>();
        int pos = 0;

        while (pos < tokens.size()) {
            Token token = tokens.get(pos);

            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.get(stack.size() - 1).type == TokenType.OPERATOR) {
                        Token top = stack.get(stack.size() - 1);
                        if ((top.op.leftAssociative && top.op.precedence >= token.op.precedence) ||
                            (!top.op.leftAssociative && top.op.precedence > token.op.precedence)) {
                            output.add(stack.remove(stack.size() - 1));
                        } else {
                            break;
                        }
                    }
                    stack.add(token);
                    break;
                case LPAREN:
                    stack.add(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.get(stack.size() - 1).type != TokenType.LPAREN) {
                        output.add(stack.remove(stack.size() - 1));
                    }
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                    }
                    stack.remove(stack.size() - 1); // Remove left parenthesis
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type " + token.type);
            }
            pos++;
        }

        while (!stack.isEmpty()) {
            Token top = stack.remove(stack.size() - 1);
            if (top.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + top.pos);
            }
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> stack = new ArrayList<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.add(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Unexpected end of expression at position " + token.pos);
                    }
                    BigDecimal b = stack.remove(stack.size() - 1);
                    BigDecimal a = stack.remove(stack.size() - 1);
                    BigDecimal result = null;
                    switch (token.op) {
                        case PLUS:
                            result = a.add(b);
                            break;
                        case MINUS:
                            result = a.subtract(b);
                            break;
                        case MULTIPLY:
                            result = a.multiply(b);
                            break;
                        case DIVIDE:
                            result = divide(a, b);
                            break;
                        default:
                            throw new IllegalStateException("Unexpected operator " + token.op);
                    }
                    stack.add(result);
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type " + token.type);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of expression");
        }

        return stack.get(0);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    static class Token {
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

        static Operator fromSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator '" + symbol + "'");
        }
    }
}