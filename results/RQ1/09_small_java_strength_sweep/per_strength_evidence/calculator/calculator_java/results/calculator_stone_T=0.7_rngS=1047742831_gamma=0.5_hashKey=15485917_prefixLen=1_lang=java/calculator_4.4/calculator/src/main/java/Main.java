import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DEFAULT_DIVISION_SCALE = 10;
    private static final MathContext MC = new MathContext(DEFAULT_DIVISION_SCALE, RoundingMode.HALF_UP);

    public static BigDecimal evaluate(final String expr) throws IllegalArgumentException {
        final List<Token> tokens = tokenize(expr);
        final List<Token> rpn = toRPN(tokens);
        final BigDecimal result = evalRPN(rpn);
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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Ignore exceptions for the demo
        }
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        final List<Token> tokens = new ArrayList<>();
        final int len = input.length();
        int position = 0;

        while (position < len) {
            final char c = input.charAt(position);

            if (c == ' ') {
                position++;
                continue;
            }

            if (c >= '0' && c <= '9') {
                final int start = position;
                while (position < len && (input.charAt(position) >= '0' || input.charAt(position) == '.')) {
                    position++;
                }
                try {
                    final BigDecimal number = new BigDecimal(input.substring(start, position));
                    tokens.add(new Token(TokenType.NUMBER, number, null, start));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number at position " + start, e);
                }
                continue;
            }

            if (c == '(' || c == ')') {
                tokens.add(c == '(' ? new Token(TokenType.LPAREN, null, null, position) : new Token(TokenType.RPAREN, null, null, position));
                position++;
                continue;
            }

            if (c == '+' || c == '-' || c == '*' || c == '/') {
                final Operator op = Operator.forSymbol(c);
                if (isUnaryMinus(op, tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c, tokens.isEmpty() || !tokens.get(tokens.size() - 1).isValue())) {
                    final int start = position;
                    position++;
                    while (position < len && input.charAt(position) == ' ') {
                        position++;
                    }
                    final int end = position;
                    while (end < len && (input.charAt(end) >= '0' || input.charAt(end) == '.' || input.charAt(end) == '-')) {
                        position++;
                    }
                    try {
                        final BigDecimal number = new BigDecimal(input.substring(start, position));
                        tokens.add(new Token(TokenType.NUMBER, number, null, start));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid unary expression at position " + start, e);
                    }
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, null, op, position));
                    position++;
                }
                continue;
            }

            throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + position);
        }

        return tokens;
    }

    private static boolean isUnaryMinus(final Operator currentOp, final Token prevToken, final char currentChar, final boolean expectingOperand) {
        if (currentOp != Operator.MINUS) {
            return false;
        }
        if (!expectingOperand) {
            return false;
        }
        if (prevToken != null && !prevToken.isOperator(TokenType.RPAREN) && !prevToken.isOperator(TokenType.OPERATOR)) {
            return false;
        }
        return true;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        final List<Token> rpn = new ArrayList<>();
        final Stack<Token> stack = new Stack<>();
        final Comparator<Operator> operatorPrecedenceComparator = Comparator.comparingInt(Operator::getPrecedence).reversed()
                .thenComparing(o -> o.isLeftAssociative() ? 0 : 1);
        
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().isOperator(TokenType.OPERATOR)) {
                        final int cmp = operatorPrecedenceComparator.compare(token.getOp(), stack.peek().getOp());
                        if (cmp > 0 || (cmp == 0 && token.getOp().isLeftAssociative())) {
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
                    while (!stack.isEmpty() && !stack.peek().isType(TokenType.LPAREN)) {
                        rpn.add(stack.pop());
                    }
                    if (stack.isEmpty() || stack.pop().isType(TokenType.NUMBER)) {
                        throw new IllegalArgumentException("Mismatched parenthesis");
                    }
                    break;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        while (!stack.isEmpty()) {
            final Token t = stack.pop();
            if (t.isOperator(TokenType.RPAREN) || t.isOperator(TokenType.LPAREN)) {
                throw new IllegalArgumentException("Mismatched parenthesis");
            }
            rpn.add(t);
        }

        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        final Stack<BigDecimal> stack = new Stack<>();
        
        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Missing operand for " + token.getOp());
                    }
                    final BigDecimal rhs = stack.pop();
                    final BigDecimal lhs = stack.pop();
                    
                    switch (token.getOp()) {
                        case PLUS:
                            stack.push(lhs.add(rhs));
                            break;
                        case MINUS:
                            stack.push(lhs.subtract(rhs));
                            break;
                        case MULTIPLY:
                            stack.push(lhs.multiply(rhs));
                            break;
                        case DIVIDE:
                            if (rhs.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.getPos());
                            }
                            stack.push(lhs.divide(rhs, MC));
                            break;
                        default:
                            throw new UnsupportedOperationException();
                    }
                    break;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of evaluation");
        }
        return stack.pop().setScale(MC.getPrecision(), MC.getRoundingMode()).stripTrailingZeros().toPlainString());
    }

    private static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        Token copyWithNewPos(int newPos) {
            return new Token(type, value, op, newPos);
        }

        boolean isType(TokenType t) {
            return type == t;
        }

        boolean isOperator(TokenType t) {
            return type == TokenType.OPERATOR && t == op;
        }

        boolean isOperator() {
            return type == TokenType.OPERATOR;
        }

        boolean isNumber() {
            return type == TokenType.NUMBER;
        }

        boolean isLParen() {
            return type == TokenType.LPAREN;
        }

        boolean isRParen() {
            return type == TokenType.RPAREN;
        }

        boolean isUnaryMinus() {
            return type == TokenType.OPERATOR && op == Operator.MINUS;
        }

        TokenType getType() {
            return type;
        }

        Operator getOp() {
            return op;
        }

        BigDecimal getValue() {
            return value;
        }

        int getPos() {
            return pos;
        }

        boolean isValue() {
            return type == TokenType.NUMBER;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 3, true), MINUS('-', 3, true), MULTIPLY('*', 4, true), DIVIDE('/', 4, true);

        private static final Map<Character, Operator> SYMBOL_OPERATOR_MAP = new EnumMap<>(Character.class);

        static {
            for (final Operator op : Operator.values()) {
                SYMBOL_OPERATOR_MAP.put(op.symbol, op);
            }
        }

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

        public static Operator forSymbol(char c) {
            final Operator op = SYMBOL_OPERATOR_MAP.get(c);
            if (op == null) {
                throw new IllegalArgumentException("Unknown symbol " + c);
            }
            return op;
        }
    }
}