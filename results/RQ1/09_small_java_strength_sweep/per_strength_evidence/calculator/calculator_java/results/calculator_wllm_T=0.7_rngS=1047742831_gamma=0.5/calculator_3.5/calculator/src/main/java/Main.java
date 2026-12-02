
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
        // Deterministic demo evaluating fixed expressions
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numBuilder = new StringBuilder();
        for (int pos = 0; pos < input.length(); pos++) {
            char ch = input.charAt(pos);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (ch >= '0' && ch <= '9' || ch == '.') {
                numBuilder.append(ch);
            } else {
                if (numBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), Operator.PLUS, numBuilder.length() + pos));
                    numBuilder.setLength(0);
                }
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch, pos, input)) {
                    tokens.add(new Token(TokenType.OPERATOR, "0", Operator.MINUS, pos));
                } else if (Operator.isOperatorSymbol(ch)) {
                    tokens.add(new Token(TokenType.OPERATOR, String.valueOf(ch), Operator.bySymbol(ch), pos));
                } else if (ch == '(') {
                    tokens.add(new Token(TokenType.LPAREN, String.valueOf(ch), Operator.PLUS, pos));
                } else if (ch == ')') {
                    tokens.add(new Token(TokenType.RPAREN, String.valueOf(ch), Operator.PLUS, pos));
                } else {
                    throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                }
            }
        }
        if (numBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), Operator.PLUS, numBuilder.length() + input.length()));
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char current, int pos, String input) {
        if (current != '-') {
            return false;
        }
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            if (input.length() == pos + 1 || !isValidNumberStart(input.charAt(pos + 1))) {
                throw new IllegalArgumentException("Invalid character '-' at position " + pos + ", expected '-' to be unary but found non-numeric or missing operand after.");
            }
            return true;
        }
        return false;
    }

    private static boolean isValidNumberStart(char next) {
        return Character.isDigit(next) || next == '.';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && precedenceLevelOf(operators.peek()) >= token.op.precedence &&
                            (token.op.precedence != operators.peek().op.precedence || !operators.peek().op.leftAssociative)) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    boolean hasLeftParen = false;
                    while (!operators.isEmpty()) {
                        Token popped = operators.pop();
                        if (popped.type == TokenType.LPAREN) {
                            hasLeftParen = true;
                            break;
                        } else {
                            rpn.add(popped);
                        }
                    }
                    if (!hasLeftParen) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' at position " + token.pos + " does not match an opening parenthesis.");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }
        while (!operators.isEmpty()) {
            Token popped = operators.pop();
            if (popped.type == TokenType.LPAREN || popped.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: found an unmatched " + popped.type + " '(' or ')' at position " + popped.pos + ".");
            }
            rpn.add(popped);
        }
        return rpn;
    }

    private static int precedenceLevelOf(Token token) {
        return token.op.precedence;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operands.push(token.value);
                    break;
                case OPERATOR:
                    if (operands.isEmpty() || operands.size() < 2) {
                        throw new IllegalArgumentException("Invalid arithmetic operation at position " + token.pos + ", too few operands found for operator " + token.value);
                    }
                    BigDecimal right = operands.pop();
                    BigDecimal left = operands.pop();
                    operands.push(token.op.eval(left, right));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected RPN token " + token.type + " at position " + token.pos);
            }
        }
        if (operands.isEmpty() || operands.size() != 1) {
            throw new IllegalArgumentException("Invalid arithmetic expression, too many operands remain after evaluation.");
        }
        return operands.pop();
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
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

        static boolean isOperatorSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return true;
                }
            }
            return false;
        }

        static Operator bySymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol '" + symbol + "'");
        }

        BigDecimal eval(BigDecimal a, BigDecimal b) {
            switch (this) {
                case PLUS:
                    return a.add(b);
                case MINUS:
                    return a.subtract(b);
                case MULTIPLY:
                    return a.multiply(b);
                case DIVIDE:
                    if (b.compareTo(BigDecimal.ZERO) == 0) {
                        throw new IllegalArgumentException("Division by zero");
                    }
                    return divide(a, b);
                default:
                    throw new IllegalArgumentException("Invalid operator '" + this + "'");
            }
        }
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, String str, Operator op, int pos) {
            this.type = type;
            this.value = type == TokenType.NUMBER ? new BigDecimal(str) : null;
            this.op = op;
            this.pos = pos;
        }
    }

    static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}