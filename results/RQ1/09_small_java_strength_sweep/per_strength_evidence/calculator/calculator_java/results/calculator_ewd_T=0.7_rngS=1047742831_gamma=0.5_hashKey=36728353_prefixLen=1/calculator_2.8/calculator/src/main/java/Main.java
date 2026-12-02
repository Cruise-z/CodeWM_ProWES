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

    static Operator fromSymbol(char symbol) {
        for (Operator op : Operator.values()) {
            if (op.symbol == symbol) {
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

    TokenType type() {
        return type;
    }

    BigDecimal value() {
        return value;
    }

    Operator op() {
        return op;
    }

    int pos() {
        return pos;
    }
}

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final BigDecimal DIVISION_SCALE = new BigDecimal("1");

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
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), pos - numberBuffer.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (pos - numberBuffer.length()));
                    }
                    numberBuffer.setLength(0);
                }
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.fromSymbol(c), pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, (BigDecimal) null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, (BigDecimal) null, pos));
                        break;
                    case ' ':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position " + pos + ": " + c);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), pos - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (pos - numberBuffer.length()));
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            if (token.type() == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.type() == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty() && operatorStack.peek().type() == TokenType.OPERATOR) {
                    Token o2 = operatorStack.peek();
                    if ((token.op().isLeftAssociative() && token.op().precedence() <= o2.op().precedence()) ||
                            (token.op().precedence() < o2.op().precedence())) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.type() == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.type() == TokenType.RPAREN) {
                while (!operatorStack.isEmpty() && operatorStack.peek().type() != TokenType.LPAREN) {
                    outputQueue.add(operatorStack.pop());
                }
                if (operatorStack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos());
                }
                operatorStack.pop(); // discard left parenthesis
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.type() + " at position " + token.pos());
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o = operatorStack.pop();
            if (o.type() == TokenType.LPAREN || o.type() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + o.pos());
            }
            outputQueue.add(o);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.type() == TokenType.NUMBER) {
                stack.push(token.value());
            } else if (token.type() == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Unexpected operator " + token.op().symbol() + " at position " + token.pos() + ": insufficient operands");
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (token.op()) {
                    case PLUS:
                        stack.push(a.add(b));
                        break;
                    case MINUS:
                        stack.push(a.subtract(b));
                        break;
                    case MULTIPLY:
                        stack.push(a.multiply(b));
                        break;
                    case DIVIDE:
                        stack.push(divide(a, b));
                        break;
                }
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.type() + " at position " + token.pos());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Evaluation stack has too many elements");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return currentChar == '-';
        }
        switch (prev.type()) {
            case OPERATOR:
            case LPAREN:
                return currentChar == '-';
            default:
                return false;
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}