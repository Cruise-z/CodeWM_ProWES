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
                tokens.add(new Token(TokenType.valueOf("L" + Character.toUpperCase(ch)), null, null, pos));
                pos++;
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                Operator op = Operator.fromSymbol(ch);
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch)) {
                    op = Operator.UNARY_MINUS;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                pos++;
            } else if (Character.isDigit(ch) || ch == '.') {
                StringBuilder sb = new StringBuilder();
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    sb.append(input.charAt(pos));
                    pos++;
                }
                try {
                    BigDecimal number = new BigDecimal(sb.toString());
                    tokens.add(new Token(TokenType.NUMBER, number, null, sb.index()));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number at position " + sb.index());
                }
            } else {
                throw new IllegalArgumentException("Invalid character at position " + pos);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && isOpOrFunc(stack.peek())
                       && ((token.op.precedence < stack.peek().op.precedence) ||
                           (token.op.precedence == stack.peek().op.precedence && token.op.leftAssociative))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty() || stack.peek().type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                stack.pop(); // Pop '('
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
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal right = stack.pop();
                BigDecimal left = null;
                if (token.op != Operator.UNARY_MINUS) {
                    left = stack.pop();
                }
                switch (token.op) {
                    case PLUS:
                        stack.push(left.add(right));
                        break;
                    case MINUS:
                        stack.push(left.subtract(right));
                        break;
                    case MULTIPLY:
                        stack.push(left.multiply(right));
                        break;
                    case DIVIDE:
                        if (right.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero at position " + token.pos);
                        }
                        stack.push(divide(left, right));
                        break;
                    case UNARY_MINUS:
                        stack.push(right.negate());
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown operator at position " + token.pos);
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type in RPN");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static boolean isOpOrFunc(Token token) {
        return token.type == TokenType.OPERATOR;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN)
               && currentChar == '-';
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true),
        UNARY_MINUS('-', 4, false); // Higher precedence to ensure correct unary handling

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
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
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }
}