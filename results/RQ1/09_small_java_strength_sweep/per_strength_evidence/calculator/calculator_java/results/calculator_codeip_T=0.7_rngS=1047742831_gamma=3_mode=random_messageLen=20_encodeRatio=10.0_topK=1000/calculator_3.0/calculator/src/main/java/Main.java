
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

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
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo evaluations
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("-5+3");
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during demo evaluations
            e.printStackTrace();
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        int pos = 0;

        for (; pos < input.length(); pos++) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                number.append(ch);
            } else {
                if (number.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, pos));
                    number.setLength(0);
                }

                switch (ch) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                    case '(':
                    case ')':
                        Token.Type type = switch (ch) {
                            case '+' -> TokenType.OPERATOR;
                            case '-' -> {
                                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos - 1))) {
                                    yield TokenType.OPERATOR;
                                } else {
                                    yield TokenType.MINUS;
                                }
                            }
                            case '*' -> TokenType.MULTIPLY;
                            case '/' -> TokenType.DIVIDE;
                            case '(' -> TokenType.LPAREN;
                            case ')' -> TokenType.RPAREN;
                            default -> throw new IllegalArgumentException("Invalid character at position " + pos);
                        };
                        Token token = new Token(type, null, Operator.forSymbol(ch), pos);
                        tokens.add(token);
                        break;
                    case ' ':
                    case '\t':
                    case '\n':
                    case '\r':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + pos);
                }
            }
        }

        if (number.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, pos));
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Deque<Token> stack = new ArrayDeque<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR || token.type == TokenType.MINUS) {
                while (!stack.isEmpty() && hasPrecedenceOver(stack.peek(), token)) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Deque<BigDecimal> stack = new ArrayDeque<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR || token.type == TokenType.MINUS) {
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                BigDecimal result;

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
                        result = divide(a, b);
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid operator at position " + token.pos);
                }

                stack.push(result);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero at position of divisor");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN)
               && currentChar == '-';
    }

    private static boolean hasPrecedenceOver(Token op1, Token op2) {
        return op1.precedence >= op2.precedence;
    }

    private static class Token {
        public static final int PLUS_PRECEDENCE = 1;
        public static final int MINUS_PRECEDENCE = 1;
        public static final int MULTIPLY_PRECEDENCE = 2;
        public static final int DIVIDE_PRECEDENCE = 2;

        public enum Type {
            NUMBER,
            OPERATOR,
            MINUS,
            LPAREN,
            RPAREN
        }

        public final Type type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        public Token(Type type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    private enum Operator {
        PLUS('+', PLUS_PRECEDENCE),
        MINUS('-', MINUS_PRECEDENCE),
        MULTIPLY('*', MULTIPLY_PRECEDENCE),
        DIVIDE('/', DIVIDE_PRECEDENCE);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = true;
        }

        public static Operator forSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol");
        }
    }
}