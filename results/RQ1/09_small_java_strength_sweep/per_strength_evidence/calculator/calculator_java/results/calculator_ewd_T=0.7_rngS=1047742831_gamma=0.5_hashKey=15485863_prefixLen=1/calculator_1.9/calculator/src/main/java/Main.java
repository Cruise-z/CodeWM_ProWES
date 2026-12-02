import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;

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
        // Deterministic demo: Evaluate a fixed expression
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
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
                        boolean unary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos - 1));
                        if (unary) {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, null, pos));
                        }
                        tokens.add(new Token(TokenType.OPERATOR, null, unary ? Operator.MINUS : Operator.PLUS, pos));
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
                        throw new IllegalArgumentException("Invalid character at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OPERATOR && prev.op.leftAssociative;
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
                    while (!operators.isEmpty() && operators.get(operators.size() - 1).type == TokenType.OPERATOR &&
                           ((operators.get(operators.size() - 1).op.precedence > token.op.precedence) ||
                            (operators.get(operators.size() - 1).op.precedence == token.op.precedence && operators.get(operators.size() - 1).op.leftAssociative))) {
                        output.add(operators.remove(operators.size() - 1));
                    }
                    operators.add(token);
                    break;
                case LPAREN:
                    operators.add(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.get(operators.size() - 1).type != TokenType.LPAREN) {
                        output.add(operators.remove(operators.size() - 1));
                    }
                    if (operators.isEmpty() || operators.get(operators.size() - 1).type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operators.remove(operators.size() - 1); // Remove left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type");
            }
        }

        while (!operators.isEmpty()) {
            Token lastOperator = operators.get(operators.size() - 1);
            if (lastOperator.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(operators.remove(operators.size() - 1));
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
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Malformed expression");
                    }
                    BigDecimal b = stack.remove(stack.size() - 1);
                    BigDecimal a = stack.remove(stack.size() - 1);
                    BigDecimal result = applyOperator(a, b, token.op);
                    stack.add(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN evaluation");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.get(0);
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unexpected operator");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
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
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('+', 2, true),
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
            return String.valueOf(symbol);
        }
    }
}