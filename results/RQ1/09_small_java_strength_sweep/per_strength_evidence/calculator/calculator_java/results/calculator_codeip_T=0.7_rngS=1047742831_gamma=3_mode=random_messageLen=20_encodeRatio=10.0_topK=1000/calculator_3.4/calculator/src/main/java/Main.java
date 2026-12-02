
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid expression: " + expr, e);
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo without I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("-3.5+4");
        try {
            evaluate("10/0");
        } catch (IllegalArgumentException e) {
            // Expected division by zero error
        }
        // Check history
        getHistory().forEach(System.out::println); // This line is just for the demonstration, not required in production code.
        clearHistory(); // This line is just for the demonstration, not required in production code.
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isDigit(ch) || ch == '.') {
                numberBuilder.append(ch);
            } else {
                if (numberBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), null, i));
                    numberBuilder.setLength(0);
                }
                switch (ch) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                    case '(':
                    case ')':
                        tokens.add(new Token(getTokenTypeForChar(ch), null, Operator.forSymbol(ch), i));
                        break;
                    case ' ':
                    case '\t':
                    case '\n':
                    case '\r':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + i + ": " + ch);
                }
            }
        }
        if (numberBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), null, input.length()));
        }
        return tokens;
    }

    private static TokenType getTokenTypeForChar(char ch) {
        switch (ch) {
            case '+':
            case '-':
            case '*':
            case '/':
                return TokenType.OPERATOR;
            case '(':
                return TokenType.LPAREN;
            case ')':
                return TokenType.RPAREN;
            default:
                return null; // Should never reach here due to prior checks
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Deque<Token> stack = new ArrayDeque<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && top(stack).type == TokenType.OPERATOR &&
                       ((top(stack).op.precedence > token.op.precedence) ||
                        (top(stack).op.precedence == token.op.precedence && top(stack).op.leftAssociative))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && top(stack).type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty() || top(stack).type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                stack.pop();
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
        Deque<BigDecimal> stack = new ArrayDeque<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal b = popWithCheck(stack, token);
                BigDecimal a;
                if (isUnaryMinus(rpn.get(rpn.indexOf(token) - 1), token.op)) {
                    stack.push(negate(b));
                } else {
                    a = popWithCheck(stack, token);
                    stack.push(token.op.apply(a, b));
                }
            }
        }
        BigDecimal result = popWithCheck(stack, null);
        if (!stack.isEmpty()) {
            throw new IllegalArgumentException("Too many operands");
        }
        return result;
    }

    private static BigDecimal popWithCheck(Deque<BigDecimal> stack, Token context) throws IllegalArgumentException {
        if (stack.isEmpty()) {
            String tokenDesc = context != null ? "'" + context.op.symbol + "'" : "operand";
            throw new IllegalArgumentException("Missing operand for " + tokenDesc);
        }
        return stack.pop();
    }

    private static BigDecimal negate(BigDecimal value) {
        return value.negate();
    }

    private static boolean isUnaryMinus(Token prevToken, Operator currentOp) {
        return (prevToken == null || prevToken.type == TokenType.OPERATOR || prevToken.type == TokenType.LPAREN)
               && currentOp == Operator.MINUS;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.equals(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static Token top(Deque<Token> stack) {
        return stack.peek();
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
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

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public static Operator forSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }

        public BigDecimal apply(BigDecimal a, BigDecimal b) {
            switch (this) {
                case PLUS:
                    return a.add(b);
                case MINUS:
                    return a.subtract(b);
                case MULTIPLY:
                    return a.multiply(b);
                case DIVIDE:
                    return divide(a, b);
                default:
                    throw new UnsupportedOperationException("Operator not implemented");
            }
        }
    }
}