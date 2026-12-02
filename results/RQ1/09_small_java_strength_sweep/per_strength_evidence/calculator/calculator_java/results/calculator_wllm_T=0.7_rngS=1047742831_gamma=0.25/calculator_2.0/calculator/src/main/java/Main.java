import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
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
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-(-2)");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString())));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number format");
                    }
                    numberBuffer.setLength(0);
                }
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.PLUS));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                            numberBuffer.append('-');
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.MULTIPLY));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.DIVIDE));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "'");
                }
            }
        }
        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString())));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number format");
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty()) {
                        Token top = operators.peek();
                        if (top.type != TokenType.OPERATOR) {
                            break;
                        }
                        if (top.op.precedence <= token.op.precedence && top.op.leftAssociative) {
                            operators.pop();
                            output.add(top);
                        } else {
                            break;
                        }
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty()) {
                        Token top = operators.peek();
                        if (top.type == TokenType.LPAREN) {
                            operators.pop();
                            break;
                        }
                        operators.pop();
                        output.add(top);
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }
        while (!operators.isEmpty()) {
            Token top = operators.peek();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            operators.pop();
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
                        throw new IllegalArgumentException("Invalid expression");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    });
                    break;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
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
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = -1;
        }

        Token(TokenType type, Operator op) {
            this.type = type;
            this.value = null;
            this.op = op;
            this.pos = -1;
        }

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
}