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
    private static final int DIVISION_SCALE = 10;
    private static final MathContext MC = new MathContext(DIVISION_SCALE, RoundingMode.HALF_UP);

    public static BigDecimal evaluate(final String expr) throws IllegalArgumentException {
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

    public static void main(final String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("2/0"); // This will throw an exception
        } catch (IllegalArgumentException e) {
            // Expected error for division by zero
        }
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == ' ') {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                addNumberIfPresent(number, tokens, i);
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Token opToken = new Token(TokenType.OPERATOR, null, Operator.forSymbol(c), i);
                        tokens.add(opToken);
                        break;
                    case '(':
                    case ')':
                        TokenType tokenType = c == '(' ? TokenType.LPAREN : TokenType.RPAREN;
                        Token parenToken = new Token(tokenType, null, null, i);
                        tokens.add(parenToken);
                        break;
                    default:
                        throw invalidChar(c);
                }
                number = new StringBuilder();
            }
        }
        addNumberIfPresent(number, tokens, input.length());
        return tokens;
    }

    private static void addNumberIfPresent(StringBuilder number, List<Token> tokens, int position) {
        if (number.length() > 0) {
            BigDecimal numValue;
            try {
                numValue = new BigDecimal(number.toString());
            } catch (NumberFormatException e) {
                throw invalidNumber(position);
            }
            tokens.add(new Token(TokenType.NUMBER, numValue, null, position));
            number.setLength(0);
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && precedence(token.op, stack.peek().op) <= 0) {
                        rpn.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && !isLeftParentheses(stack.peek())) {
                        rpn.add(stack.pop());
                    }
                    if (!isLeftParentheses(stack.peek())) {
                        throw missingLeftParentheses(token.pos);
                    }
                    stack.pop(); // remove '('
                    break;
                default:
                    throw invalidToken(token);
            }
        }

        while (!stack.isEmpty()) {
            if (isLeftParentheses(stack.peek())) {
                throw unmatchedLeftParentheses(stack.pop().pos);
            }
            rpn.add(stack.pop());
        }

        return rpn;
    }

    private static boolean isLeftParentheses(Token token) {
        return token.type == TokenType.LPAREN;
    }

    private static int precedence(Operator a, Operator b) {
        return Integer.compare(a.precedence, b.precedence);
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
                        throw insufficientOperands(token.op.symbol, token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op) {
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
                                throw divideByZero(b, token.pos);
                            }
                            stack.push(a.divide(b, MC));
                            break;
                        default:
                            throw invalidToken(token);
                    }
                    break;
                default:
                    throw invalidToken(token);
            }
        }

        if (stack.size() != 1) {
            throw malformedExpression();
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(final Token prev, final char currentChar) {
        return currentChar == '-' && (prev == null || prev.type != TokenType.NUMBER && !isRightParentheses(prev));
    }

    private static boolean isRightParentheses(final Token token) {
        return token.type == TokenType.RPAREN;
    }

    private static IllegalArgumentException invalidChar(char c) {
        return new IllegalArgumentException("Invalid character '" + c + "' detected.");
    }

    private static IllegalArgumentException invalidNumber(int pos) {
        return new IllegalArgumentException("Malformed number detected at position " + pos);
    }

    private static IllegalArgumentException invalidToken(Token token) {
        return new IllegalArgumentException("Unexpected token type " + token.type.name() + " detected at position " + token.pos);
    }

    private static IllegalArgumentException unmatchedLeftParentheses(int pos) {
        return new IllegalArgumentException("Unmatched '(' detected at position " + pos);
    }

    private static IllegalArgumentException missingLeftParentheses(int pos) {
        return new IllegalArgumentException("Missing '(' for ')' detected at position " + pos);
    }

    private static IllegalArgumentException insufficientOperands(char op, int pos) {
        return new IllegalArgumentException("Insufficient operands for operator '" + op + "' detected at position " + pos);
    }

    private static IllegalArgumentException divideByZero(BigDecimal divisor, int pos) {
        return new IllegalArgumentException("Attempted to divide by zero '" + divisor + "' detected at position " + pos);
    }

    private static IllegalArgumentException malformedExpression() {
        return new IllegalArgumentException("The expression cannot be evaluated due to incorrect format.");
    }

    public static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            if ((type == TokenType.NUMBER && value == null) || (type == TokenType.OPERATOR && op == null)) {
                throw invalidToken(null);
            }
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        @Override
        public String toString() {
            if (type == TokenType.NUMBER) {
                return "Token{NUMBER=" + value + "}";
            }
            if (type == TokenType.OPERATOR) {
                return "Token{OPERATOR=" + op.name() + "}";
            }
            if (type == TokenType.LPAREN) {
                return "Token{LPAREN}";
            }
            if (type == TokenType.RPAREN) {
                return "Token{RPAREN}";
            }
            throw invalidToken(null);
        }
    }

    public static class Operator {
        public static final Operator PLUS = new Operator('+', 1, true);
        public static final Operator MINUS = new Operator('-', 1, true);
        public static final Operator MULTIPLY = new Operator('*', 2, true);
        public static final Operator DIVIDE = new Operator('/', 2, true);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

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
                    throw invalidChar(symbol);
            }
        }

        @Override
        public String toString() {
            return "Operator{" +
                    "symbol=" + symbol +
                    ", precedence=" + precedence +
                    ", leftAssociative=" + leftAssociative +
                    '}';
        }

        @Override
        public int compareTo(Object o) {
            if (!(o instanceof Operator)) {
                return -1;
            }
            Operator other = (Operator) o;
            if (this.precedence == other.precedence) {
                return Boolean.compare(this.leftAssociative, other.leftAssociative);
            }
            return Integer.compare(this.precedence, other.precedence);
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Operator)) {
                return false;
            }
            Operator other = (Operator) o;
            return symbol == other.symbol && precedence == other.precedence && leftAssociative == other.leftAssociative;
        }

        @Override
        public int hashCode() {
            return symbol + Integer.hashCode(precedence) + Boolean.hashCode(leftAssociative);
        }
    }

    public static enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }
}