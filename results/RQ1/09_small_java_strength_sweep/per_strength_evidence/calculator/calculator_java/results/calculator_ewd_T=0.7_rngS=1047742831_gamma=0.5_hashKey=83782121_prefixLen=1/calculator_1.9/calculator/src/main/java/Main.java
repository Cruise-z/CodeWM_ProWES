import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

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
        // Deterministic demo evaluates fixed expressions (no I/O)
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        try {
            evaluate("1/0");
        } catch (IllegalArgumentException e) {
            // Expected exception, do nothing
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char ch = input.charAt(pos);
            if (ch == ' ') {
                pos++;
                continue;
            } else if (ch == '(' || ch == ')') {
                tokens.add(new Token(TokenType.valueOf("L" + ch), null, null, pos));
                pos++;
            } else if (isDigitOrDot(ch)) {
                StringBuilder sb = new StringBuilder();
                boolean hasDot = false;
                while (pos < input.length() && (isDigitOrDot(input.charAt(pos)))) {
                    char digit = input.charAt(pos);
                    if (digit == '.') {
                        if (hasDot) {
                            throw new IllegalArgumentException("Invalid number format at position " + pos);
                        }
                        hasDot = true;
                    }
                    sb.append(digit);
                    pos++;
                }
                try {
                    BigDecimal number = new BigDecimal(sb.toString());
                    tokens.add(new Token(TokenType.NUMBER, number, null, pos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format at position " + pos);
                }
            } else if (isOperator(ch)) {
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch, input, pos)) {
                    tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, null, pos));
                }
                Operator op = Operator.fromSymbol(ch);
                tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
            }
        }
        return tokens;
    }

    private static boolean isDigitOrDot(char ch) {
        return Character.isDigit(ch) || ch == '.';
    }

    private static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, String input, int pos) {
        if (currentChar != '-') {
            return false;
        }
        if (prev == null) {
            return true;
        }
        if (prev.type == TokenType.LPAREN) {
            return true;
        }
        if (prev.type == TokenType.OPERATOR) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && isOperator(stack.peek().type)
                            && ((Operator) token.op).getPrecedence() <= ((Operator) stack.peek().op).getPrecedence()
                            && ((Operator) token.op).isLeftAssociative()) {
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
                    if (stack.isEmpty() || stack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                    }
                    stack.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }

        while (!stack.isEmpty()) {
            Token remaining = stack.pop();
            if (remaining.type == TokenType.LPAREN || remaining.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(remaining);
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
                    BigDecimal right = stack.pop();
                    BigDecimal left = stack.pop();
                    BigDecimal result = null;
                    switch (token.op) {
                        case PLUS:
                            result = left.add(right);
                            break;
                        case MINUS:
                            result = left.subtract(right);
                            break;
                        case MULTIPLY:
                            result = left.multiply(right);
                            break;
                        case DIVIDE:
                            if (right.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            result = divide(left, right);
                            break;
                        default:
                            throw new IllegalArgumentException("Unexpected operator at position " + token.pos);
                    }
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }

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

        public char getSymbol() {
            return symbol;
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }

        public static Operator fromSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol");
        }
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
}