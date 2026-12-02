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

            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
                continue;
            }

            if (numberBuffer.length() > 0) {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos - numberBuffer.length()));
                numberBuffer.setLength(0);
            }

            switch (c) {
                case '+':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                    prevOperator = Operator.PLUS;
                    break;
                case '-':
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                        numberBuffer.append(c); // Unary minus treated as part of the number
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                        prevOperator = Operator.MINUS;
                    }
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

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - numberBuffer.length()));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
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
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR) {
                        Token top = operators.peek();
                        if (top.op.precedence >= token.op.precedence &&
                            (top.op.precedence > token.op.precedence || !top.op.leftAssociative)) {
                            rpn.add(operators.pop());
                        } else {
                            break;
                        }
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty()) {
                        Token top = operators.pop();
                        if (top.type == TokenType.LPAREN) {
                            break;
                        } else if (top.type == TokenType.OPERATOR) {
                            rpn.add(top);
                        } else {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                    }
                    if (operators.isEmpty() || operators.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operators.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }

        while (!operators.isEmpty()) {
            Token top = operators.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            rpn.add(top);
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
                        throw new IllegalArgumentException("Invalid expression: insufficient operands");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(token.op.apply(a, b));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many operands");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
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

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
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
                    return Main.divide(a, b);
                default:
                    throw new IllegalArgumentException("Unknown operator: " + this);
            }
        }
    }
}