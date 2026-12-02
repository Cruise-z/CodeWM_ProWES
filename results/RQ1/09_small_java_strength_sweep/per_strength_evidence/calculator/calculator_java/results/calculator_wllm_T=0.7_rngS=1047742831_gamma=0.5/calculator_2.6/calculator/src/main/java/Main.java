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
        // Deterministic demo evaluates fixed expressions (no I/O)
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        Operator prevOperator = null;

        for (int pos = 0; pos < input.length(); pos++) {
            char c = input.charAt(pos);

            if (Character.isWhitespace(c)) {
                continue;
            }

            if (Character.isDigit(c) || c == '.') {
                if (prevOperator == Operator.MINUS && (numberBuffer.length() == 0 || (numberBuffer.length() == 1 && numberBuffer.charAt(0) == '-'))) {
                    numberBuffer.append(c);
                } else {
                    if (numberBuffer.length() > 0) {
                        addNumberToken(tokens, numberBuffer);
                        numberBuffer.setLength(0);
                    }
                    numberBuffer.append(c);
                }
            } else if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                if (numberBuffer.length() == 0) {
                    numberBuffer.append('-');
                } else {
                    addNumberToken(tokens, numberBuffer);
                    numberBuffer.setLength(0);
                    numberBuffer.append('-');
                }
            } else {
                if (numberBuffer.length() > 0) {
                    addNumberToken(tokens, numberBuffer);
                    numberBuffer.setLength(0);
                }

                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        prevOperator = Operator.PLUS;
                        break;
                    case '-':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                        prevOperator = Operator.MINUS;
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, pos));
                        prevOperator = Operator.MULTIPLY;
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, pos));
                        prevOperator = Operator.DIVIDE;
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        prevOperator = null;
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        prevOperator = null;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + pos);
                }
            }
        }

        if (numberBuffer.length() > 0) {
            addNumberToken(tokens, numberBuffer);
        }

        return tokens;
    }

    private static void addNumberToken(List<Token> tokens, StringBuilder numberBuffer) throws IllegalArgumentException {
        try {
            BigDecimal value = new BigDecimal(numberBuffer.toString());
            tokens.add(new Token(TokenType.NUMBER, value, null, numberBuffer.length() - 1));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number: " + numberBuffer.toString(), e);
        }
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
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR &&
                            ((operators.peek().op.precedence > token.op.precedence) ||
                                    (operators.peek().op.precedence == token.op.precedence && token.op.leftAssociative))) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.peek().type != TokenType.LPAREN) {
                        rpn.add(operators.pop());
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: no matching '(' found for ')'", token.pos);
                    }
                    operators.pop();
                    if (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR) {
                        rpn.add(operators.pop());
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token: " + token.type + " at position " + token.pos);
            }
        }
        while (!operators.isEmpty()) {
            Token op = operators.pop();
            if (op.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: no matching ')' found for '(", op.pos);
            }
            rpn.add(op);
        }
        return rpn;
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
                        throw new IllegalArgumentException("Insufficient operands for operator '" + token.op.symbol + "'", token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(token.op.apply(a, b));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token: " + token.type + " at position " + token.pos);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: leftover values on stack");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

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
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        BigDecimal apply(BigDecimal a, BigDecimal b) {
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
                    throw new IllegalArgumentException("Unknown operator: " + this);
            }
        }
    }
}