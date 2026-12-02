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

    TokenType getType() {
        return type;
    }

    BigDecimal getValue() {
        return value;
    }

    Operator getOp() {
        return op;
    }

    int getPosition() {
        return pos;
    }
}

public class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());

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
            evaluate("10/2");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isWhitespace(ch)) {
                pos++;
            } else if (Character.isDigit(ch) || ch == '.') {
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                String numStr = input.substring(start, pos);
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numStr), start));
            } else if (ch == '+') {
                tokens.add(new Token(TokenType.OPERATOR, Operator.PLUS, pos++));
            } else if (ch == '-') {
                if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN ||
                        tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR) {
                    if (pos + 1 < input.length() && Character.isDigit(input.charAt(pos + 1))) {
                        pos++; // skip '-'
                        int start = pos;
                        while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                            pos++;
                        }
                        String numStr = "-" + input.substring(start, pos);
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numStr), start - 1));
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, pos++));
                    }
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, pos++));
                }
            } else if (ch == '*') {
                tokens.add(new Token(TokenType.OPERATOR, Operator.MULTIPLY, pos++));
            } else if (ch == '/') {
                tokens.add(new Token(TokenType.OPERATOR, Operator.DIVIDE, pos++));
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, pos++));
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, pos++));
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + pos + ": " + ch);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            if (token.getType() == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.getType() == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty() && operatorStack.peek().getType() == TokenType.OPERATOR) {
                    Token o2 = operatorStack.peek();
                    Token o1 = token;
                    if ((o2.getOp().isLeftAssociative() && o2.getOp().precedence() >= o1.getOp().precedence()) ||
                            (o2.getOp().precedence() > o1.getOp().precedence())) {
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
                    outputQueue.add(operatorStack.pop());
                }
                if (operatorStack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPosition());
                }
                operatorStack.pop(); // discard left parenthesis
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }

        while (!operatorStack.isEmpty()) {
            Token token = operatorStack.pop();
            if (token.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPosition());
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
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Too few operands at position " + token.getPosition());
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (token.getOp()) {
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
                    default:
                        throw new IllegalStateException("Unexpected operator: " + token.getOp());
                }
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Too many operands");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }
}