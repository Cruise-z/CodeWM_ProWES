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
            evaluate("7-3/2");
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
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
                        if (pos == 0 || isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos - 1))) {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos, true));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos, false));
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

    private static boolean isUnaryMinus(Token prev, char prevChar) {
        return prev == null || !(prev.type == TokenType.NUMBER || prev.type == TokenType.RPAREN)
               && (Character.isWhitespace(prevChar) || Operator.valueOf(prevChar) != null || prevChar == '(');
    }

    private static Operator Operator(char c) {
        switch (c) {
            case '+': return Operator.PLUS;
            case '-': return Operator.MINUS;
            case '*': return Operator.MULTIPLY;
            case '/': return Operator.DIVIDE;
            default: throw new IllegalArgumentException("Unknown operator '" + c + "'");
        }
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
                            (top.op.precedence == token.op.precedence && top.op.leftAssociative) ||
                            (top.op == Operator.MINUS && top.op == token.op)) {
                            stack.pop();
                            output.add(top);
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
                        Token top = stack.pop();
                        if (top.type == TokenType.OPERATOR) {
                            output.add(top);
                        } else {
                            throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                        }
                    }
                    if (stack.isEmpty() || stack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                    }
                    stack.pop(); // Remove left parenthesis
                    break;
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + top.pos);
            }
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Missing operand for " + token.op.symbol + " at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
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
                            if (b.equals(BigDecimal.ZERO)) {
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            result = divide(a, b);
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown operator '" + token.op.symbol + "' at position " + token.pos);
                    }
                    stack.push(result);
                    break;
            }
        }

        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Empty expression after evaluation");
        }

        if (stack.size() > 1) {
            throw new IllegalArgumentException("Too many operands after evaluation");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP).stripTrailingZeros();
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;
        boolean unary;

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
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
        
        static Operator valueOf(char c) {
            switch (c) {
                case '+': return PLUS;
                case '-': return MINUS;
                case '*': return MULTIPLY;
                case '/': return DIVIDE;
                default: return null;
            }
        }
    }
}