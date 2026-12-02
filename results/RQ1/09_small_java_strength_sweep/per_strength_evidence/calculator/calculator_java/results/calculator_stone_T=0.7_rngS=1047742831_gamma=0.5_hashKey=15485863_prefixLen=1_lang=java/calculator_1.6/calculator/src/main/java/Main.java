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
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    numberBuffer.setLength(0);
                }

                if (c == '+' || c == '-' || c == '*' || c == '/') {
                    Operator op = Operator.fromSymbol(c);
                    if (op == null) {
                        throw new IllegalArgumentException("Invalid operator '" + c + "' at position " + pos);
                    }
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                } else if (!Character.isWhitespace(c)) {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
        }

        for (int i = 1; i < tokens.size(); i++) {
            Token prev = tokens.get(i - 1);
            Token current = tokens.get(i);
            if (current.getType() == TokenType.OPERATOR && current.getOp() == Operator.MINUS &&
                (prev.getType() == TokenType.OPERATOR || prev.getType() == TokenType.LPAREN)) {
                tokens.set(i, new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.UNARY_MINUS, current.getPos()));
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR) {
                        Token top = stack.peek();
                        if (top.getOp().isLeftAssociative() && top.getOp().getPrecedence() >= token.getOp().getPrecedence()) {
                            output.add(stack.pop());
                        } else if (top.getOp().getPrecedence() > token.getOp().getPrecedence()) {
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
                    while (!stack.isEmpty() && stack.peek().getType() != TokenType.LPAREN) {
                        output.add(stack.pop());
                    }
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    stack.pop(); // Pop the left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.getType());
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.getType() == TokenType.LPAREN || top.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    BigDecimal right = stack.pop();
                    BigDecimal left = stack.isEmpty() ? BigDecimal.ZERO : stack.pop();
                    BigDecimal result = applyOperator(left, right, token.getOp());
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.getType());
            }
        }

        if (stack.isEmpty() || stack.size() > 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.getType() == TokenType.OPERATOR || prev.getType() == TokenType.LPAREN) && currentChar == '-';
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static BigDecimal applyOperator(BigDecimal left, BigDecimal right, Operator op) {
        switch (op) {
            case PLUS:
                return left.add(right);
            case MINUS:
                return left.subtract(right);
            case MULTIPLY:
                return left.multiply(right);
            case DIVIDE:
                return divide(left, right);
            case UNARY_MINUS:
                return right.negate();
            default:
                throw new IllegalArgumentException("Unknown operator " + op);
        }
    }

    private static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        public TokenType getType() {
            return type;
        }

        public BigDecimal getValue() {
            return value;
        }

        public Operator getOp() {
            return op;
        }

        public int getPos() {
            return pos;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true),
        UNARY_MINUS('-', 4, false);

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
            for (Operator op : Operator.values()) {
                if (op.getSymbol() == symbol) {
                    return op;
                }
            }
            return null;
        }
    }
}