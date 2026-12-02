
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
        evaluate("5-3/2");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numBuilder = new StringBuilder();
        input = input.replaceAll("\\s+", "");

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                numBuilder.append(c);
                continue;
            }

            if (numBuilder.length() > 0) {
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, i));
                    numBuilder.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number at position " + (i - numBuilder.length()) + ": " + e.getMessage());
                }
            }

            switch (c) {
                case '+':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                    break;
                case '-':
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c, i, input)) {
                        numBuilder.append(c); // Unary minus becomes part of the number
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                    }
                    break;
                case '*':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                    break;
                case '/':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid character at position " + i + ": " + c);
            }
        }

        if (numBuilder.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, input.length() - numBuilder.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (input.length() - numBuilder.length()) + ": " + e.getMessage());
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, int pos, String input) {
        // Unary minus occurs if '-' is the first char, or if it's preceded by a left parenthesis
        return prev == null || prev.type == TokenType.LPAREN || (prev.type == TokenType.OPERATOR && (prev.op == Operator.PLUS || prev.op == Operator.MINUS || prev.op == Operator.MULTIPLY || prev.op == Operator.DIVIDE));
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> opStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!opStack.isEmpty() && opStack.peek().type == TokenType.OPERATOR) {
                        Token top = opStack.peek();
                        boolean lessOrEqualPrecedence = top.op.precedence <= token.op.precedence;
                        boolean rightAssociative = !top.op.leftAssociative && top.op.precedence == token.op.precedence;
                        if (lessOrEqualPrecedence && rightAssociative) break;
                        if (lessOrEqualPrecedence && !rightAssociative) break;
                        rpn.add(opStack.pop());
                    }
                    opStack.push(token);
                    break;
                case LPAREN:
                    opStack.push(token);
                    break;
                case RPAREN:
                    while (!opStack.isEmpty() && opStack.peek().type != TokenType.LPAREN) {
                        rpn.add(opStack.pop());
                    }
                    if (opStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: no matching '(' for ')'", token.pos);
                    }
                    opStack.pop();
                    if (!opStack.isEmpty() && opStack.peek().type == TokenType.OPERATOR) {
                        rpn.add(opStack.pop());
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token at position " + token.pos + ": " + token);
            }
        }

        while (!opStack.isEmpty()) {
            Token top = opStack.pop();
            if (top.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: no matching ')' for '(", top.pos);
            }
            rpn.add(top);
        }

        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    valueStack.push(token.value);
                    break;
                case OPERATOR:
                    if (valueStack.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands for operator " + token.op.symbol + " at position " + token.pos);
                    }
                    BigDecimal b = valueStack.pop();
                    BigDecimal a = valueStack.pop();
                    valueStack.push(token.op.eval(a, b));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token at position " + token.pos + ": " + token);
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalArgumentException("Unexpected state: stack should contain exactly one result");
        }

        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}

class Token {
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

    @Override
    public String toString() {
        return "Token{" +
                "type=" + type +
                ", value=" + value +
                ", op=" + op +
                ", pos=" + pos +
                '}';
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

    BigDecimal eval(BigDecimal a, BigDecimal b) {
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
                throw new IllegalArgumentException("Unknown operator " + this);
        }
    }
}