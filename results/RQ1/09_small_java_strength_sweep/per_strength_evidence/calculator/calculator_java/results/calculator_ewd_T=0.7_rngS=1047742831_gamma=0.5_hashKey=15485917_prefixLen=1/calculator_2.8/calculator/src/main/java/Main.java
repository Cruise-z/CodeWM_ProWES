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
        StringBuilder number = new StringBuilder();
        char prevChar = 0;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == ' ') {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                if (number.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, i));
                    number.setLength(0);
                }
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Token.Operator op = Operator.forSymbol(c);
                        if (isUnaryMinus(prevChar, c, tokens)) {
                            throw new IllegalArgumentException("Unexpected unary minus at position " + i);
                        }
                        tokens.add(new Token(TokenType.OPERATOR, null, op, i));
                        break;
                    case '(':
                    case ')':
                        TokenType type = (c == '(') ? TokenType.LPAREN : TokenType.RPAREN;
                        tokens.add(new Token(type, null, null, i));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
            prevChar = c;
        }
        if (number.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, tokens.size()));
        }
        return tokens;
    }

    private static boolean isUnaryMinus(char prevChar, char currentChar, List<Token> tokens) {
        return currentChar == '-' && 
               (tokens.isEmpty() || 
                tokens.get(tokens.size() - 1).getType() != TokenType.NUMBER && 
                tokens.get(tokens.size() - 1).getType() != TokenType.RPAREN);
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
                        Token top = stack.peek();
                        if ((top.getOp().isLeftAssociative() && top.getOp().getPrecedence() >= token.getOp().getPrecedence()) ||
                            (!top.getOp().isLeftAssociative() && top.getOp().getPrecedence() > token.getOp().getPrecedence())) {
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
                    if (stack.isEmpty() || stack.pop().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.getType());
            }
        }
        while (!stack.isEmpty()) {
            Token token = stack.pop();
            if (token.getType() == TokenType.LPAREN || token.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            rpn.add(token);
        }
        return rpn;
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
                        throw new IllegalArgumentException("Too few operands for operator " + token.getOp().getSymbol() + " at position " + token.getPos());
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
                        default:
                            throw new IllegalArgumentException("Unexpected operator: " + token.getOp());
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.getType());
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Too many values on the stack at end of evaluation");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    public static class Token {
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
            if (type != TokenType.NUMBER) {
                throw new UnsupportedOperationException("Value available only for NUMBER tokens");
            }
            return value;
        }

        public Operator getOp() {
            if (type != TokenType.OPERATOR) {
                throw new UnsupportedOperationException("Operator available only for OPERATOR tokens");
            }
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

        public static class Operator {
            private final char symbol;
            private final int precedence;
            private final boolean leftAssociative;

            private Operator(char symbol, int precedence, boolean leftAssociative) {
                this.symbol = symbol;
                this.precedence = precedence;
                this.leftAssociative = leftAssociative;
            }

            public static Operator forSymbol(char symbol) {
                switch (symbol) {
                    case '+':
                        return PLUS;
                    case '-':
                        return MINUS;
                    case '*':
                        return MULTIPLY;
                    case '/':
                        return DIVIDE;
                    default:
                        throw new IllegalArgumentException("Unknown operator: " + symbol);
                }
            }

            @Override
            public String toString() {
                return String.valueOf(symbol);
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

            public static final Operator PLUS = new Operator('+', 2, true);
            public static final Operator MINUS = new Operator('-', 2, true);
            public static final Operator MULTIPLY = new Operator('*', 3, true);
            public static final Operator DIVIDE = new Operator('/', 3, true);
        }

        public enum TokenType {
            NUMBER, OPERATOR, LPAREN, RPAREN
        }
    }
}