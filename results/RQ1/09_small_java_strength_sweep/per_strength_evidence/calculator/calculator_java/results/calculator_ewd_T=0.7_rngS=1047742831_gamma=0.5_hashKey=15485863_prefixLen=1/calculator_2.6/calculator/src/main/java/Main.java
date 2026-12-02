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
                    tokens.add(new Token(TokenType.NUMBER, buffer.toString(), null, pos));
                    buffer.setLength(0);
                }
                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos - 1))) {
                            tokens.add(new Token(TokenType.NUMBER, "-0", null, pos));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                        }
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
                        throw invalidCharacter(ch, pos);
                }
            }
            pos++;
        }

        if (buffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, buffer.toString(), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        List<Token> stack = new ArrayList<>();
        int pos = 0;

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.get(stack.size() - 1).type == TokenType.OPERATOR) {
                        Token top = stack.get(stack.size() - 1);
                        if ((top.op.precedence >= token.op.precedence && top.op.leftAssociative) ||
                            top.op.precedence > token.op.precedence) {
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
                    if (stack.isEmpty() || stack.get(stack.size() - 1).type != TokenType.LPAREN) {
                        throw mismatchedParenthesis(pos);
                    }
                    stack.remove(stack.size() - 1); // Remove left parenthesis
                    break;
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.remove(stack.size() - 1);
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw mismatchedParenthesis(pos);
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
                        throw invalidExpression(token.pos);
                    }
                    BigDecimal b = stack.remove(stack.size() - 1);
                    BigDecimal a = stack.remove(stack.size() - 1);
                    stack.add(applyOperator(a, b, token.op, token.pos));
                    break;
                default:
                    throw invalidExpression(token.pos);
            }
        }

        if (stack.size() != 1) {
            throw invalidExpression(-1);
        }

        return stack.get(0);
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op, int pos) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            default:
                throw invalidOperator(op.symbol, pos);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw divisionByZero();
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    private static IllegalArgumentException invalidCharacter(char c, int pos) {
        return new IllegalArgumentException(String.format("Invalid character '%c' at position %d", c, pos));
    }

    private static IllegalArgumentException invalidExpression(int pos) {
        return new IllegalArgumentException(String.format("Invalid expression at position %d", pos));
    }

    private static IllegalArgumentException invalidOperator(char c, int pos) {
        return new IllegalArgumentException(String.format("Invalid operator '%c' at position %d", c, pos));
    }

    private static IllegalArgumentException mismatchedParenthesis(int pos) {
        return new IllegalArgumentException(String.format("Mismatched parenthesis at position %d", pos));
    }

    private static IllegalArgumentException divisionByZero() {
        return new IllegalArgumentException("Division by zero");
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, String value, Operator op, int pos) {
            this.type = type;
            this.value = value != null ? new BigDecimal(value) : null;
            this.op = op;
            this.pos = pos;
        }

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

        static Operator fromSymbol(char c) {
            for (Operator op : Operator.values()) {
                if (op.symbol == c) {
                    return op;
                }
            }
            throw invalidOperator(c, -1); // This exception won't be reached due to earlier parsing checks
        }
    }
}