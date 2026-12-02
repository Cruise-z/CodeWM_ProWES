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
            evaluate("2-3");
            evaluate("2/3");
            evaluate("2/-3");
            evaluate("2-(-3)");
            evaluate("2*-(3)");
            evaluate("2-3*4+5/2");
            evaluate("2+3*(4-5)");
            evaluate("2+(3-5)*4");
            evaluate("2+3*(4-5)/2");
            evaluate("2+3*(4-5)/(2+1)");
            evaluate("2+3*(4-5)/(2+1)-6");
            evaluate("2+3*(4-5)/(2+1)-6*7");
            evaluate("2+3*(4-5)/(2+1)-6*7/8");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17-18");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17-18*19");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17-18*19/20");
        } catch (IllegalArgumentException e) {
            System.out.println("Evaluation failed: " + e.getMessage());
        }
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
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos));
                    buffer.setLength(0);
                }

                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos + 1))) {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos, true));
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
                        throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                }
            }
            pos++;
        }

        if (buffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char next) {
        if (prev == null) {
            return true;
        }
        return prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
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
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                           stack.peek().op.precedence >= token.op.precedence &&
                           (stack.peek().op.precedence > token.op.precedence || stack.peek().op.leftAssociative)) {
                        output.add(stack.pop());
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
                    stack.pop(); // Pop the left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type);
            }
        }

        while (!stack.isEmpty()) {
            Token t = stack.pop();
            if (t.type == TokenType.LPAREN || t.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(t);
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
                            stack.push(divide(a, b));
                            break;
                        default:
                            throw new IllegalArgumentException("Unexpected operator " + token.op);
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
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;
        final boolean unary;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unary = false;
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos, boolean unary) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unary = unary;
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