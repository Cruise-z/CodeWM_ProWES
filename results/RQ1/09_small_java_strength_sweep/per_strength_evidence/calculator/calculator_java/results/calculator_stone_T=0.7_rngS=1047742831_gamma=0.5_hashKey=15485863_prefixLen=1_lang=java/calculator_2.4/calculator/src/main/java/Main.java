import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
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
            evaluate("10/3");
            evaluate("5-3");
            evaluate("7*8");
            evaluate("2+(3*4)");
            evaluate("2+3*(4-1)");
            evaluate("2+3*(-1)");
            evaluate("2+-3");
            evaluate("-2+3");
            evaluate("2/-3");
        } catch (IllegalArgumentException e) {
            // Handle exceptions as needed for demo purposes
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                sb.append(c);
            } else {
                if (sb.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, i - sb.length()));
                    sb.setLength(0);
                }
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(i + 1))) {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, i));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, i));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (sb.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, input.length() - sb.length()));
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char next) {
        if (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                        Token top = stack.peek();
                        if ((top.op.precedence > token.op.precedence) ||
                            (top.op.precedence == token.op.precedence && top.op.leftAssociative)) {
                            output.add(stack.pop());
                        } else {
                            break;
                        }
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        output.add(stack.pop());
                    }
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    stack.pop(); // Remove left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type);
            }
        }
        while (!stack.isEmpty()) {
            Token top = stack.pop();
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
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Missing operand before operator " + token.op.symbol);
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
                        default:
                            throw new IllegalArgumentException("Unexpected operator " + token.op.symbol);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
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
    }
}