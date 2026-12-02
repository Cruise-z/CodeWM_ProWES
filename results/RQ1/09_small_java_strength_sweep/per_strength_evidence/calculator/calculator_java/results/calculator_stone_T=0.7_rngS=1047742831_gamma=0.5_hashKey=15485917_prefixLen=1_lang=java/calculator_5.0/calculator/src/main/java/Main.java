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
                } catch (final NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + start, e);
                }
                continue;
            }

            if (c == '+') {
                tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, position));
            } else if (c == '-') {
                final Token prevToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                final boolean unary = isUnaryMinus(prevToken, c);
                tokens.add(unary ? new Token(TokenType.OPERATOR, null, Operator.UNARY_MINUS, position)
                                : new Token(TokenType.OPERATOR, null, Operator.MINUS, position));
            } else if (c == '*') {
                tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, position));
            } else if (c == '/') {
                tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, position));
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, position));
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, position));
            } else {
                throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + position);
            }
            position++;
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        final List<Token> rpn = new ArrayList<>();
        final Stack<Token> stack = new Stack<>();
        final Comparator<Operator> precedenceComparator = Comparator.comparingInt(operator -> -operator.precedence);
        
        for (final Token t : tokens) {
            switch (t.type) {
                case NUMBER:
                    rpn.add(t);
                    break;
                case OPERATOR:
                    while (!stack.empty() && 
                           stack.peek().type == TokenType.OPERATOR &&
                           precedenceComparator.compare(t.op, stack.peek().op) <= 0 &&
                           ((precedenceComparator.compare(t.op, stack.peek().op) != 0) || !t.op.isLeftAssociative)) {
                        rpn.add(stack.pop());
                    }
                    stack.push(t);
                    break;
                case LPAREN:
                    stack.push(t);
                    break;
                case RPAREN:
                    while (!stack.empty() && stack.peek().type != TokenType.LPAREN) {
                        rpn.add(stack.pop());
                    }
                    if (stack.empty()) {
                        throw new IllegalArgumentException("Unmatched parenthesis");
                    }
                    stack.pop(); // Discard the matching left parenthesis
                    break;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        while (!stack.empty()) {
            final Token t = stack.pop();
            if (t.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Unmatched parenthesis");
            }
            if (t.type == TokenType.OPERATOR) {
                rpn.add(t);
            }
        }

        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        final Stack<BigDecimal> stack = new Stack<>();
        
        for (final Token t : rpn) {
            switch (t.type) {
                case NUMBER:
                    stack.push(t.value);
                    break;
                case OPERATOR:
                    if (stack.empty()) {
                        throw new IllegalArgumentException("Unexpected operator " + t.op.symbol + " with empty stack at position " + t.pos);
                    }
                    final BigDecimal rhs = stack.pop();
                    
                    BigDecimal lhs;
                    if (t.op == Operator.UNARY_MINUS) {
                        lhs = stack.pop().negate();
                        stack.push(lhs.subtract(rhs));
                    } else {
                        if (stack.empty()) {
                            throw new IllegalArgumentException("Unexpected operator " + t.op.symbol + " with empty second operand at position " + t.pos);
                        }
                        
                        lhs = stack.pop();                        
                        switch (t.op) {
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
                                if (BigDecimal.ZERO.equals(rhs)) {
                                    throw new IllegalArgumentException("Division by zero at position " + t.pos);
                                }
                                stack.push(lhs.divide(rhs, MC));
                                break;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    }
                    break;
                case LPAREN:
                case RPAREN:
                    throw new UnsupportedOperationException();
            }
        }

        if (stack.empty()) {
            throw new IllegalArgumentException("Empty stack at end of evaluation");
        }

        final BigDecimal result = stack.pop();
        if (!stack.empty()) {
            throw new IllegalArgumentException("Multiple results remain on the stack at end of evaluation");
        }

        return result;
    }

    private static boolean isUnaryMinus(final Token prev, final char currentChar) {
        return prev == null || 
                (prev.type == TokenType.OPERATOR && !Operator.isBinary(prev.op.symbol)) ||
                (prev.type == TokenType.LPAREN);
    }

    private static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType t, BigDecimal val, Operator o, int position) {
            type = t;
            value = val;
            op = o;
            pos = position;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true), MINUS('-', 2, true), UNARY_MINUS('~', 3, false), MULTIPLY('*', 3, true), DIVIDE('/', 3, true);
        
        final char symbol;
        final int precedence;
        final boolean leftAssociative;
        
        Operator(char s, int prec, boolean assoc) {
            symbol = s;
            precedence = prec;
            leftAssociative = assoc;
        }
        
        static boolean isBinary(char sym) {
            for (final Operator op : Operator.values()) {
                if (sym == op.symbol && !Operator.isUnaryMinus(op)) {
                    return true;
                }
            }
            return false;
        }
    
        static boolean isUnaryMinus(Operator oper) {
            return oper == UNARY_MINUS;
        }
    }
}