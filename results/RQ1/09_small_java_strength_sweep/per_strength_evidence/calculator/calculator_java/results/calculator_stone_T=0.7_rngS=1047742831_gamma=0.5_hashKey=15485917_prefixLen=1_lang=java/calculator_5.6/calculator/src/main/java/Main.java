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
        System.out.println(getHistory());
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        final List<Token> tokens = new ArrayList<>();
        final int len = input.length();
        int i = 0;
        while (i < len) {
            final char c = input.charAt(i);
            if (c == ' ') {
                i++;
                continue;
            }
            if (c >= '0' && c <= '9') {
                int start = i;
                while (i < len && (input.charAt(i) >= '0' && input.charAt(i) <= '9' || input.charAt(i) == '.')) {
                    i++;
                }
                final String number = input.substring(start, i);
                try {
                    final BigDecimal value = new BigDecimal(number);
                    tokens.add(new Token(TokenType.NUMBER, value, null, start));
                } catch (final NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number: '" + number + "'", e);
                }
                continue;
            }
            if ("+-*/()".indexOf(c) != -1) {
                final Operator op = Operator.forSymbol(c);
                if (c == '-' && !isUnaryMinus(prevToken(tokens), c)) {
                    op = Operator.MINUS;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, i));
            } else {
                throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + i);
            }
            i++;
        }
        balanceTokens(tokens);
        return tokens;
    }

    private static boolean isUnaryMinus(final Token prev, final char minusSign) {
        if (prev == null) {
            return true;
        }
        switch (prev.type) {
            case OPERATOR:
                return true;
            case RPAREN:
                return true;
            default:
                return false;
        }
    }

    private static Token prevToken(final List<Token> tokens) {
        if (!tokens.isEmpty()) {
            return tokens.get(tokens.size() - 1);
        }
        return null;
    }

    private static void balanceTokens(final List<Token> tokens) {
        final int size = tokens.size();
        if (size == 0) {
            return;
        }
        final Map<Operator, Integer> openCount = new EnumMap<>(Operator.class);

        for (int i = 0; i < size; i++) {
            final Token t = tokens.get(i);
            if (t.type == TokenType.LPAREN) {
                openCount.putIfAbsent(Operator.PAREN, 0);
                openCount.put(Operator.PAREN, openCount.get(Operator.PAREN) + 1);
            } else if (t.type == TokenType.RPAREN) {
                if (!openCount.containsKey(Operator.PAREN) || openCount.get(Operator.PAREN) <= 0) {
                    throw new IllegalArgumentException("Unmatched closing parenthesis");
                }
                openCount.put(Operator.PAREN, openCount.get(Operator.PAREN) - 1);
            }
        }

        if (openCount.containsKey(Operator.PAREN) && openCount.get(Operator.PAREN) > 0) {
            throw new IllegalArgumentException("Unmatched opening parentheses(s)");
        }
    }

    private static List<Token> toRPN(List<Token> infix) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        
        for (Token token : infix) {
            switch (token.type) {
            case NUMBER:
                rpn.add(token);
                break;
            case OPERATOR:
                while(!stack.empty() && 
                      stack.peek().type == TokenType.OPERATOR && 
                      precedenceComparator(token.op, stack.peek().op) <= 0) {
                    rpn.add(stack.pop());
                }
                stack.push(token);
                break;
            case LPAREN:
                stack.push(token);
                break;
            case RPAREN:
                while(!stack.empty() && 
                      stack.peek().type != TokenType.LPAREN) {
                    rpn.add(stack.pop());
                }
                if(stack.empty()) {
                    throw new IllegalArgumentException("Unmatched closing parenthesis");
                }
                stack.pop(); // Discard the matching left parenthesis
                break;
            default:
                throw new AssertionError(); // Unhandled token type
            }
        }

        while(!stack.empty()) {
            if(stack.peek().type == TokenType.PAREN) {
                throw new IllegalArgumentException("Unmatched parenthesis");
            }
            rpn.add(stack.pop());
        }

        return rpn;
    }

    private static int precedenceComparator(final Operator a, final Operator b) {
        if (a == b) {
            return a.leftAssociative ? 0 : 1;
        }
        return Integer.compare(a.precedence, b.precedence);
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Deque<BigDecimal> stack = new LinkedList<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Too few operands for " + token.op.symbol);
                }
                final BigDecimal rhs = stack.pop();
                final BigDecimal lhs = stack.pop();
                final BigDecimal res = applyOperator(token.op, lhs, rhs);
                stack.push(res);
            } else {
                throw new AssertionError(); // Unhandled token type
            }
        }

        if (stack.size() != 1) {
            throw new AssertionError(); // RPN evaluation did not reduce down to a single result
        }
        return stack.pop().setScale(MC.getPrecision(), MC.getRoundingMode()).stripTrailingZeros();
    }

    private static BigDecimal applyOperator(Operator op, BigDecimal lhs, BigDecimal rhs) {
        switch (op) {
            case PLUS:
                return lhs.add(rhs).setScale(MC);
            case MINUS:
                return lhs.subtract(rhs).setScale(MC);
            case MULTIPLY:
                return lhs.multiply(rhs).setScale(MC);
            case DIVIDE:
                if (BigDecimal.ZERO.equals(rhs)) {
                    throw new IllegalArgumentException("Division by zero is not allowed at position " + op.pos);
                }
                return lhs.divide(rhs, MC);
            default:
                throw new AssertionError(); // Unhandled operator
        }
    }

    private static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType t, BigDecimal val, Operator o, int position) {
            this.type = t;
            this.value = t == TokenType.NUMBER ? val : null;
            this.op = t == TokenType.OPERATOR ? o : null;
            this.pos = position;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 3, true), MINUS('-', 3, true), MULTIPLY('*', 4, true), DIVIDE('/', 4, true), PAREN(' ', 0, false);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char sym, int prec, boolean assoc) {
            this.symbol = sym;
            this.precedence = prec;
            this.leftAssociative = assoc;
        }

        static Operator forSymbol(char sym) {
            for (final Operator op : Operator.values()) {
                if (sym == op.symbol) {
                    return op;
                }
            }
            throw new AssertionError(); // Unhandled symbol
        }
    }
}