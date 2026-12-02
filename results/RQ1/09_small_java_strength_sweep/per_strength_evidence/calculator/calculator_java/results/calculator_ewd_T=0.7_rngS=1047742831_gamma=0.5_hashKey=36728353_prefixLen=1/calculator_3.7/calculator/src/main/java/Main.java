import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

enum TokenType {
    NUMBER,
    OPERATOR,
    LPAREN,
    RPAREN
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
        switch (symbol) {
            case '+':
                return PLUS;
            case '-':
                return MINUS;
            case '*':
                return MULTIPLY;
            case '/':
                return DIVIDE;
            default:
                throw new IllegalArgumentException("Invalid operator: " + symbol);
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

    Token(TokenType type, char opSymbol, int pos) {
        this.type = type;
        this.op = Operator.fromSymbol(opSymbol);
        this.value = null;
        this.pos = pos;
    }

    public TokenType getType() {
        return type;
    }

    public BigDecimal getValue() {
        return value;
    }

    public Operator getOp() {
        return op;
    }

    public int getPosition() {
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
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
            evaluate("5 - (1.5 + 3) * 2");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder currentNumber = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char c = input.charAt(position);
            if (Character.isDigit(c) || c == '.') {
                currentNumber.append(c);
            } else {
                if (currentNumber.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNumber.toString()), position - currentNumber.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (position - currentNumber.length()));
                    }
                    currentNumber.setLength(0);
                }
                if (c == ' ') {
                } else if (c == '+') {
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(position))) {
                        tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, position));
                    }
                    tokens.add(new Token(TokenType.OPERATOR, c, position));
                } else if (c == '-') {
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(position))) {
                        tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, position));
                    }
                    tokens.add(new Token(TokenType.OPERATOR, c, position));
                } else if (c == '*') {
                    tokens.add(new Token(TokenType.OPERATOR, c, position));
                } else if (c == '/') {
                    tokens.add(new Token(TokenType.OPERATOR, c, position));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, c, position));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, c, position));
                } else {
                    throw new IllegalArgumentException("Unexpected character at position " + position);
                }
            }
            position++;
        }

        if (currentNumber.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNumber.toString()), position - currentNumber.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (position - currentNumber.length()));
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) return true;
        return prev.getType() == TokenType.LPAREN || prev.getType() == TokenType.OPERATOR;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            if (token.getType() == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.getType() == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty()) {
                    Token o2 = operatorStack.peek();
                    if (o2.getType() == TokenType.OPERATOR && ((o2.getOp().getPrecedence() > token.getOp().getPrecedence())
                            || (o2.getOp().getPrecedence() == token.getOp().getPrecedence()
                            && o2.getOp().isLeftAssociative()))) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.getType() == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.getType() == TokenType.RPAREN) {
                while (!operatorStack.isEmpty() && operatorStack.peek().getType() != TokenType.LPAREN) {
                    Token o2 = operatorStack.pop();
                    if (o2.getType() == TokenType.LPAREN)
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPosition());
                    outputQueue.add(o2);
                }
                if (!operatorStack.isEmpty() && operatorStack.peek().getType() != TokenType.LPAREN)
                    throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPosition());
                operatorStack.pop(); // discard left parenthesis
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }

        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().getType() == TokenType.LPAREN)
                throw new IllegalArgumentException("Mismatched parenthesis at position " + operatorStack.peek().getPosition());
            outputQueue.add(operatorStack.pop());
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                valueStack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                if (valueStack.size() < 2)
                    throw new IllegalArgumentException("Too few operands for operation " + token.getOp().getSymbol());
                BigDecimal b = valueStack.pop();
                BigDecimal a = valueStack.pop();
                switch (token.getOp()) {
                    case PLUS:
                        valueStack.push(a.add(b));
                        break;
                    case MINUS:
                        valueStack.push(a.subtract(b));
                        break;
                    case MULTIPLY:
                        valueStack.push(a.multiply(b));
                        break;
                    case DIVIDE:
                        if (b.compareTo(BigDecimal.ZERO) == 0)
                            throw new IllegalArgumentException("Division by zero at position " + token.getPosition());
                        valueStack.push(divide(a, b));
                        break;
                    default:
                        throw new IllegalStateException("Unexpected operator " + token.getOp());
                }
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }

        if (valueStack.size() != 1)
            throw new IllegalStateException("Unexpected size of value stack at the end of expression");

        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}