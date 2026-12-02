import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    public static Operator fromSymbol(char symbol) {
        for (Operator op : Operator.values()) {
            if (op.getSymbol() == symbol) {
                return op;
            }
        }
        throw new IllegalArgumentException("Invalid operator: " + symbol);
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
        // Deterministic demo without I/O
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if necessary for the demo
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuilder.append(currentChar);
                pos++;
            } else {
                if (numberBuilder.length() > 0) {
                    try {
                        BigDecimal number = new BigDecimal(numberBuilder.toString());
                        tokens.add(new Token(TokenType.NUMBER, number, pos - numberBuilder.length()));
                        numberBuilder.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position: " + (pos - numberBuilder.length()), e);
                    }
                }
                switch (currentChar) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar)) {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, pos));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.fromSymbol(currentChar), pos));
                        }
                        pos++;
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, pos));
                        pos++;
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, pos));
                        pos++;
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position: " + pos);
                }
            }
        }

        if (numberBuilder.length() > 0) {
            try {
                BigDecimal number = new BigDecimal(numberBuilder.toString());
                tokens.add(new Token(TokenType.NUMBER, number, pos - numberBuilder.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position: " + (pos - numberBuilder.length()), e);
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.getType() != TokenType.NUMBER || prev.getType() == TokenType.RPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        List<Token> operatorStack = new ArrayList<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token top = operatorStack.get(operatorStack.size() - 1);
                        if (top.getType() == TokenType.OPERATOR &&
                                ((top.getOp().getPrecedence() > token.getOp().getPrecedence()) ||
                                        (top.getOp().getPrecedence() == token.getOp().getPrecedence() && top.getOp().isLeftAssociative()))) {
                            operatorStack.remove(operatorStack.size() - 1);
                            outputQueue.add(top);
                        } else {
                            break;
                        }
                    }
                    operatorStack.add(token);
                    break;
                case LPAREN:
                    operatorStack.add(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty()) {
                        Token top = operatorStack.remove(operatorStack.size() - 1);
                        if (top.getType() == TokenType.LPAREN) {
                            break;
                        }
                        outputQueue.add(top);
                    }
                    if (operatorStack.isEmpty() || operatorStack.get(operatorStack.size() - 1).getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses at position: " + token.getPos());
                    }
                    operatorStack.remove(operatorStack.size() - 1);
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token top = operatorStack.remove(operatorStack.size() - 1);
            if (top.getType() == TokenType.LPAREN || top.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position: " + top.getPos());
            }
            outputQueue.add(top);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> stack = new ArrayList<>();

        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.add(token.getValue());
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Invalid expression: not enough operands at position: " + token.getPos());
                    }
                    BigDecimal b = stack.remove(stack.size() - 1);
                    BigDecimal a = stack.remove(stack.size() - 1);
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
                            result = divide(a, b);
                            break;
                        default:
                            throw new UnsupportedOperationException("Unsupported operator: " + token.getOp().getSymbol());
                    }
                    stack.add(result);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid token type: " + token.getType() + " at position: " + token.getPos());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many operands");
        }

        return stack.get(0);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}