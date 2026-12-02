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
                throw new IllegalArgumentException("Invalid operator: " + ch);
        }
    }
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    Token(TokenType type, BigDecimal value, Operator op, int pos) {
        this.type = type;
        this.value = value;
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
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
                continue;
            }
            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    BigDecimal numberValue;
                    try {
                        numberValue = new BigDecimal(numberBuffer.toString());
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (pos - numberBuffer.length()), e);
                    }
                    tokens.add(new Token(TokenType.NUMBER, numberValue, null, pos - numberBuffer.length()));
                    numberBuffer.setLength(0);
                }
                switch (currentChar) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.fromChar(currentChar), pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position " + pos + ": " + currentChar);
                }
            }
            pos++;
        }
        if (numberBuffer.length() > 0) {
            try {
                BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, numberValue, null, pos - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (pos - numberBuffer.length()), e);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() && operatorStack.peek().getType() == TokenType.OPERATOR) {
                        Token o2 = operatorStack.peek();
                        if ((token.getOp().isLeftAssociative() && token.getOp().getPrecedence() <= o2.getOp().getPrecedence()) ||
                            (!token.getOp().isLeftAssociative() && token.getOp().getPrecedence() < o2.getOp().getPrecedence())) {
                            outputQueue.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().getType() != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty() || operatorStack.pop().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPos());
                    }
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token token = operatorStack.pop();
            if (token.getType() == TokenType.LPAREN || token.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPos());
            }
            outputQueue.add(token);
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
                            throw new IllegalArgumentException("Division by zero at position " + token.getPos());
                        }
                        result = divide(a, b);
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected operator in RPN: " + token.getOp());
                }
                stack.push(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected state in RPN evaluation");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return currentChar == '-';
        }
        switch (prev.getType()) {
            case OPERATOR:
                return currentChar == '-';
            case LPAREN:
                return currentChar == '-';
            default:
                return false;
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}