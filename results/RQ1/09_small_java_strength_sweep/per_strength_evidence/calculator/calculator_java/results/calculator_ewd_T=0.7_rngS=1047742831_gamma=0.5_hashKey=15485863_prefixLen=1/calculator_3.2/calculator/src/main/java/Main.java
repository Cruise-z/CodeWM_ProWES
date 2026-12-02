import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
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
            evaluate("7-3/2");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                numberBuffer.append(ch);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    numberBuffer.setLength(0);
                }
                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        Token lastToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                        boolean unary = isUnaryMinus(lastToken, input.charAt(pos - 1));
                        tokens.add(new Token(TokenType.OPERATOR, null, unary ? Operator.UNARY_MINUS : Operator.MINUS, pos));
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

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - 1));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        List<Token> operators = new ArrayList<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && operators.get(operators.size() - 1).type == TokenType.OPERATOR) {
                        Token top = operators.get(operators.size() - 1);
                        if ((top.op.leftAssociative && top.op.precedence >= token.op.precedence) ||
                            top.op.precedence > token.op.precedence) {
                            operators.remove(operators.size() - 1);
                            output.add(top);
                        } else {
                            break;
                        }
                    }
                    operators.add(token);
                    break;
                case LPAREN:
                    operators.add(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.get(operators.size() - 1).type != TokenType.LPAREN) {
                        Token top = operators.remove(operators.size() - 1);
                        output.add(top);
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses in expression at position " + token.pos);
                    }
                    operators.remove(operators.size() - 1); // Remove left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }

        while (!operators.isEmpty()) {
            Token top = operators.get(operators.size() - 1);
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses in expression at position " + top.pos);
            }
            operators.remove(operators.size() - 1);
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> stack = new ArrayList<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.add(token.value);
                    break;
                case OPERATOR:
                    BigDecimal b;
                    BigDecimal a;
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Missing operand for operator at position " + token.pos);
                    }
                    if (Operator.UNARY_MINUS.equals(token.op)) {
                        a = stack.remove(stack.size() - 1);
                        stack.add(a.negate());
                        break;
                    }
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Missing operand for operator at position " + token.pos);
                    }
                    b = stack.remove(stack.size() - 1);
                    a = stack.remove(stack.size() - 1);
                    stack.add(applyOperator(a, b, token.op, token.pos));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }

        if (stack.isEmpty() || stack.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN evaluation");
        }

        return stack.get(0);
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op, int pos) {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            case UNARY_MINUS:
                return a.negate();
            default:
                throw new IllegalArgumentException("Unexpected operator " + op + " at position " + pos);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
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

        @Override
        public String toString() {
            switch (type) {
                case NUMBER:
                    return "NUMBER(" + value + ")";
                case OPERATOR:
                    return "OPERATOR(" + op + ")";
                case LPAREN:
                case RPAREN:
                    return type.name();
                default:
                    return super.toString();
            }
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true),
        UNARY_MINUS('-', 4, false);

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
            return String.valueOf(symbol);
        }

        static Operator fromSymbol(char c) {
            for (Operator op : Operator.values()) {
                if (op.symbol == c) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator symbol '" + c + "'");
        }

        static Operator fromName(String name) {
            for (Operator op : Operator.values()) {
                if (op.name().equals(name)) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator name '" + name + "'");
        }

        static Comparator<Operator> byPrecedenceThenAssociativity() {
            return Comparator.comparingInt((Operator op) -> -op.precedence)
                           .thenComparingInt(op -> op.leftAssociative ? -1 : 1);
        }
    }
}