import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);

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
        } catch (IllegalArgumentException e) {
            System.out.println("Error during demo: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        Token prevToken = null;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                        tokens.add(new Token(TokenType.NUMBER, numberValue, null, i));
                        numberBuffer.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + i);
                    }
                }
                switch (c) {
                    case '+':
                    case '-':
                        Token opToken = new Token(TokenType.OPERATOR, null, Operator.fromSymbol(c), i);
                        if (isUnaryMinus(prevToken, c)) {
                            if (!tokens.isEmpty() && tokens.get(tokens.size() - 1).getType() != TokenType.NUMBER) {
                                throw new IllegalArgumentException("Unexpected unary minus at position " + i);
                            }
                            tokens.add(opToken);
                            prevToken.setType(TokenType.UNARY_MINUS);
                        } else {
                            tokens.add(opToken);
                            prevToken = opToken;
                        }
                        break;
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.fromSymbol(c), i));
                        prevToken = tokens.get(tokens.size() - 1);
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, i));
                        prevToken = tokens.get(tokens.size() - 1);
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, i));
                        prevToken = tokens.get(tokens.size() - 1);
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuffer.length() > 0) {
            try {
                BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, numberValue, null, numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at end of input");
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.getType() != TokenType.NUMBER && prev.getType() != TokenType.RPAREN)
                && currentChar == '-';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR) {
                        Token op = stack.peek();
                        if (compareOperators(op, token) <= 0) {
                            rpn.add(stack.pop());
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
                        rpn.add(stack.pop());
                    }
                    if (!stack.isEmpty() && stack.peek().getType() == TokenType.LPAREN) {
                        stack.pop(); // Discard the left parenthesis
                    } else {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.getType());
            }
        }
        while (!stack.isEmpty()) {
            Token remaining = stack.pop();
            if (remaining.getType() == TokenType.LPAREN || remaining.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            rpn.add(remaining);
        }
        return rpn;
    }

    private static int compareOperators(Token a, Token b) {
        int precedenceDiff = Integer.compare(a.getOp().getPrecedence(), b.getOp().getPrecedence());
        if (precedenceDiff != 0) {
            return precedenceDiff;
        }
        return a.getOp().isLeftAssociative() ? -1 : 1;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Missing operand for operator " + token.getOp());
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.getOp()) {
                        case PLUS:
                            stack.push(a.add(b, MC));
                            break;
                        case MINUS:
                            stack.push(a.subtract(b, MC));
                            break;
                        case MULTIPLY:
                            stack.push(a.multiply(b, MC));
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.getPos());
                            }
                            stack.push(divide(a, b));
                            break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.getType());
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of RPN expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    private static class Token {
        private TokenType type;
        private BigDecimal value;
        private Operator op;
        private int pos;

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

        @Override
        public String toString() {
            switch (type) {
                case NUMBER:
                    return "NUMBER(" + value + ")";
                case OPERATOR:
                    return "OPERATOR(" + op + ")";
                case LPAREN:
                    return "LPAREN";
                case RPAREN:
                    return "RPAREN";
                default:
                    return "UNKNOWN";
            }
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public static Operator fromSymbol(char symbol) {
            for (Operator o : Operator.values()) {
                if (o.symbol == symbol) {
                    return o;
                }
            }
            throw new IllegalArgumentException("Unknown operator: " + symbol);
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

        @Override
        public String toString() {
            return Character.toString(symbol);
        }
    }
}