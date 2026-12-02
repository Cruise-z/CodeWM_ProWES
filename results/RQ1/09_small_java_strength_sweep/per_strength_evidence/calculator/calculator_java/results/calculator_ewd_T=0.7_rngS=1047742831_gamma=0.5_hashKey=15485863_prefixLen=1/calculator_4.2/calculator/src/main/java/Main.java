import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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
        // Deterministic demo evaluates fixed expressions (no I/O)
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("7-3");
            evaluate("8/2");
            clearHistory(); // Optional: clear history after demo for isolation of tests
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder buffer = new StringBuilder();
        int pos = 0;
        
        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                buffer.append(ch);
            } else {
                if (buffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos - buffer.length()));
                    buffer.setLength(0);
                }
                
                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        boolean unary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos - 1));
                        if (unary) {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, null, pos));
                        }
                        tokens.add(unary ? new Token(TokenType.OPERATOR, null, Operator.MINUS, pos, -1) : new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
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
                        throw new IllegalArgumentException("Unexpected character '" + ch + "' at position " + pos);
                }
            }
            
            pos++;
        }

        if (buffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos - buffer.length()));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char prevChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        List<Token> stack = new ArrayList<>();
        int pos = 0;

        for (; pos < tokens.size(); pos++) {
            Token t = tokens.get(pos);

            switch (t.type) {
                case NUMBER:
                    output.add(t);
                    break;
                case OPERATOR:
                    while (stack.size() > 0 && stack.get(stack.size() - 1).type == TokenType.OPERATOR && 
                           (((stack.get(stack.size() - 1).op.precedence >= t.op.precedence) && t.op.leftAssociative) 
                            || stack.get(stack.size() - 1).op.precedence > t.op.precedence)) {
                        Token poppedOp = stack.remove(stack.size() - 1);
                        output.add(poppedOp);
                    }
                    stack.add(t);
                    break;
                case LPAREN:
                    stack.add(t);
                    break;
                case RPAREN:
                    Token topOfStack = stack.size() > 0 ? stack.get(stack.size() - 1) : null;

                    if (topOfStack == null) {
                        throw new IllegalArgumentException("Mismatched parentheses") + " at position " + t.pos);
                    }

                    while (topOfStack.type != TokenType.LPAREN) {
                        Token poppedOp = stack.remove(stack.size() - 1);
                        output.add(poppedOp);

                        if (stack.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parentheses") + " at position " + t.pos);
                        }
                        
                        topOfStack = stack.size() > 0 ? stack.get(stack.size() - 1) : null;
                    }

                    if (topOfStack.type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses") + " at position " + t.pos);
                    } 

                    stack.remove(stack.size() - 1); // Remove left parenthesis
                    break;
            }
        }

        while (stack.size() > 0) {
            Token t = stack.remove(stack.size() - 1);
            if (t.type == TokenType.LPAREN || t.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses") + " at position " + t.pos);
            } 
            output.add(t);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> stack = new ArrayList<>();
        int pos = 0;

        for (; pos < rpn.size(); pos++) {
            Token t = rpn.get(pos);

            switch (t.type) {
                case NUMBER:
                    stack.add(t.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Missing operand" + " before operator at position " + t.pos);
                    }
                    BigDecimal b = stack.remove(stack.size() - 1);
                    BigDecimal a = stack.remove(stack.size() - 1);
                    
                    stack.add(applyOperator(a, b, t.op, pos));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + t.type + " at position " + t.pos);
            }
        }

        if (stack.isEmpty() || stack.size() != 1) {
            throw new IllegalArgumentException("Incomplete expression" + " evaluation");
        }

        return stack.remove(0);
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op, int pos) throws IllegalArgumentException {
        BigDecimal result = BigDecimal.ZERO;

        switch (op) {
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
                if (b.equals(BigDecimal.ZERO)) {
                    throw new IllegalArgumentException("Division by zero" + " at position " + pos);
                }
                result = divide(a, b);
                break;
        }

        return result;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP).stripTrailingZeros();
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos, int dummy) {
            this.type = type;
            this.value = value.negate();
            this.op = Operator.MINUS;
            this.pos = pos;
        }

        @Override
        public String toString() {
            switch (type) {
                case NUMBER:
                    return "NUMBER(" + value + ")";
                case OPERATOR:
                    return "OPERATOR(" + op + ")";
                case LPAREN:
                case RPAREN:
                default:
                    return type.name();
            }
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN;
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        @Override
        public String toString() {
            return Character.toString(symbol);
        }

        static Operator get(char c) {
            for (Operator op : Operator.values()) {
                if (op.symbol == c) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator '" + c + "'");
        }
    }
}