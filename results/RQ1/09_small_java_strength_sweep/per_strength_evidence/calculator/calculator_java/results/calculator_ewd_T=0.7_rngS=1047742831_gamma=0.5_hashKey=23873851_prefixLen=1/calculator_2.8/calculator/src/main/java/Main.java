import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

enum TokenType {
    NUMBER, OPERATOR, LPAREN, RPAREN
}

enum Operator {
    PLUS('+', 1, true),
    MINUS('-', 1, true),
    MULTIPLY('*', 2, true),
    DIVIDE('/', 2, true);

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

    public static Operator fromChar(char ch) {
        switch (ch) {
            case '+':
                return PLUS;
            case '-':
                return MINUS;
            case '*':
                return MULTIPLY;
            case '/':
                return DIVIDE;
            default:
                throw new IllegalArgumentException("Invalid operator character: " + ch);
        }
    }
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    Token(TokenType type, BigDecimal value, int pos) {
        this.type = type;
        this.value = value;
        this.op = null;
        this.pos = pos;
    }

    Token(TokenType type, Operator op, int pos) {
        this.type = type;
        this.value = null;
        this.op = op;
        this.pos = pos;
    }

    TokenType getType() {
        return type;
    }

    BigDecimal getValue() {
        return value;
    }

    Operator getOp() {
        return op;
    }

    int getPos() {
        return pos;
    }
}

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int i = 0;
        while (i < input.length()) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                int startPos = i;
                while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                    i++;
                }
                try {
                    BigDecimal number = new BigDecimal(input.substring(startPos, i));
                    tokens.add(new Token(TokenType.NUMBER, number, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos, e);
                }
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                Operator operator = Operator.fromChar(c);
                if (isUnaryMinus(tokens, c)) {
                    if (c == '-') {
                        int startPos = i;
                        i++;
                        while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                            i++;
                        }
                        try {
                            BigDecimal number = new BigDecimal("-" + input.substring(startPos + 1, i));
                            tokens.add(new Token(TokenType.NUMBER, number, startPos));
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Malformed number at position " + startPos, e);
                        }
                    } else {
                        throw new IllegalArgumentException("Unexpected unary plus at position " + i);
                    }
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, operator, i++));
                }
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, i++));
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, i++));
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + i);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR ||
                tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR &&
                           ((stack.peek().getOp().isLeftAssociative() && stack.peek().getOp().getPrecedence() >= token.getOp().getPrecedence()) ||
                            (!stack.peek().getOp().isLeftAssociative() && stack.peek().getOp().getPrecedence() > token.getOp().getPrecedence()))) {
                        outputQueue.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().getType() != TokenType.LPAREN) {
                        if (stack.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                        outputQueue.add(stack.pop());
                    }
                    if (stack.isEmpty() || stack.pop().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().getType() == TokenType.LPAREN || stack.peek().getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(stack.pop());
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                BigDecimal result;
                switch (token.getOp()) {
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
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero");
                        }
                        result = divide(a, b);
                        break;
                    default:
                        throw new UnsupportedOperationException("Unsupported operator");
                }
                stack.push(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}