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
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isWhitespace(c)) {
                pos++;
                continue;
            }

            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    numberBuffer.setLength(0);
                }

                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                            throw new IllegalArgumentException("Invalid unary minus at position " + pos);
                        }
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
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
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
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
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR &&
                           (operators.peek().op.precedence > token.op.precedence ||
                            (operators.peek().op.precedence == token.op.precedence && operators.peek().op.leftAssociative))) {
                        output.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.peek().type != TokenType.LPAREN) {
                        output.add(operators.pop());
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                    }
                    operators.pop(); // Pop the left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }

        while (!operators.isEmpty()) {
            Token op = operators.pop();
            if (op.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + op.pos);
            }
            output.add(op);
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
                        throw new IllegalArgumentException("Insufficient operands for operator at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(token.op.apply(a, b));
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

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private static enum Operator {
        PLUS('+', 2, true) {
            @Override
            public BigDecimal apply(BigDecimal a, BigDecimal b) {
                return a.add(b);
            }
        },
        MINUS('-', 2, true) {
            @Override
            public BigDecimal apply(BigDecimal a, BigDecimal b) {
                return a.subtract(b);
            }
        },
        MULTIPLY('*', 3, true) {
            @Override
            public BigDecimal apply(BigDecimal a, BigDecimal b) {
                return a.multiply(b);
            }
        },
        DIVIDE('/', 3, true) {
            @Override
            public BigDecimal apply(BigDecimal a, BigDecimal b) {
                return divide(a, b);
            }
        };

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public abstract BigDecimal apply(BigDecimal a, BigDecimal b);
    }

    private static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }
}