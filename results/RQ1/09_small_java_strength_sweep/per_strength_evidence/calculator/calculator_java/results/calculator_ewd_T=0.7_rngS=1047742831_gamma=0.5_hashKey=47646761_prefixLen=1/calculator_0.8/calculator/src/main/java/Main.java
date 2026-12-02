import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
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

    char symbol() {
        return symbol;
    }

    int precedence() {
        return precedence;
    }

    boolean isLeftAssociative() {
        return leftAssociative;
    }
}

class Token {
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
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("10/3");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i - numberBuffer.length()));
                    numberBuffer.setLength(0);
                }
                switch (c) {
                    case '+':
                    case '-':
                        Operator op = (c == '-' && isUnaryMinus(tokens, c)) ? Operator.MINUS : Operator.PLUS;
                        tokens.add(new Token(TokenType.OPERATOR, null, op, i));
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
                    case ' ':
                        // Ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + i + ": " + c);
                }
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - numberBuffer.length()));
        }
        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (tokens.isEmpty()) {
            return true;
        }
        Token lastToken = tokens.get(tokens.size() - 1);
        return lastToken.type != TokenType.NUMBER && lastToken.type != TokenType.RPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token topToken = operatorStack.peek();
                        if (topToken.type == TokenType.OPERATOR) {
                            if ((topToken.op.precedence() > token.op.precedence()) ||
                                    (topToken.op.precedence() == token.op.precedence() && topToken.op.isLeftAssociative())) {
                                outputQueue.add(operatorStack.pop());
                                continue;
                            }
                        }
                        break;
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty()) {
                        Token topToken = operatorStack.pop();
                        if (topToken.type == TokenType.LPAREN) {
                            break;
                        }
                        outputQueue.add(topToken);
                    }
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop();
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token topToken = operatorStack.pop();
            if (topToken.type == TokenType.LPAREN || topToken.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(topToken);
        }
        return outputQueue;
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
                        throw new IllegalArgumentException("Malformed expression");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    };
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN: " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}