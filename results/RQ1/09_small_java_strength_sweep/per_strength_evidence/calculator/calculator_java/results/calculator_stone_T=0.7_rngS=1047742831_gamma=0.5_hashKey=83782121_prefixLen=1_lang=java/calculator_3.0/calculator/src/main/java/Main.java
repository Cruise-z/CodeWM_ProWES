import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid expression: " + e.getMessage());
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo: evaluate some fixed expressions
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (numberBuffer.length() > 0) {
                if (!Character.isDigit(ch) && ch != '.') {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i));
                    numberBuffer.setLength(0);
                }
            }
            switch (ch) {
                case '+':
                    addTokenIfNumber(tokens, numberBuffer, i);
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                    break;
                case '-':
                    addTokenIfNumber(tokens, numberBuffer, i);
                    if (isUnaryMinus(tokens, ch)) {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                    }
                    break;
                case '*':
                    addTokenIfNumber(tokens, numberBuffer, i);
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                    break;
                case '/':
                    addTokenIfNumber(tokens, numberBuffer, i);
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                    break;
                case '(':
                    addTokenIfNumber(tokens, numberBuffer, i);
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                    break;
                case ')':
                    addTokenIfNumber(tokens, numberBuffer, i);
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                    break;
                default:
                    if (Character.isDigit(ch) || ch == '.') {
                        numberBuffer.append(ch);
                    } else {
                        throw new IllegalArgumentException("Unexpected character at position " + i);
                    }
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length()));
        }
        return tokens;
    }

    private static void addTokenIfNumber(List<Token> tokens, StringBuilder numberBuffer, int pos) {
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
            numberBuffer.setLength(0);
        }
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR ||
            tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR &&
                           ((Operator.getPrecedence(stack.peek().getOp()) > Operator.getPrecedence(token.getOp())) ||
                            (Operator.getPrecedence(stack.peek().getOp()) == Operator.getPrecedence(token.getOp()) &&
                             Operator.getLeftAssociative(stack.peek().getOp())))) {
                        output.add(stack.pop());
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
                    if (stack.isEmpty() || stack.peek().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    stack.pop();
                    break;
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
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.getOp()) {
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
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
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
        PLUS('+', 1, true), MINUS('-', 1, true), MULTIPLY('*', 2, true), DIVIDE('/', 2, true);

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

        public boolean getLeftAssociative() {
            return leftAssociative;
        }

        public static int getPrecedence(Operator op) {
            return op.precedence;
        }

        public static boolean getLeftAssociative(Operator op) {
            return op.leftAssociative;
        }
    }
}