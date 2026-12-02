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
                try {
                    BigDecimal value = new BigDecimal(numStr);
                    tokens.add(new Token(TokenType.NUMBER, value, start));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number at position " + start);
                }
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos))) {
                    if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() != TokenType.NUMBER) {
                        tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, pos));
                    }
                    tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, pos));
                } else {
                    Operator op = Operator.fromSymbol(ch);
                    tokens.add(new Token(TokenType.OPERATOR, op, pos));
                }
                pos++;
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, pos));
                pos++;
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + pos);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        if (prev == null) {
            return true;
        }
        switch (prev.getType()) {
            case OPERATOR:
            case LPAREN:
                return true;
            default:
                return false;
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    Operator currentOp = token.getOp();
                    while (!operators.isEmpty() && operators.peek().getType() == TokenType.OPERATOR) {
                        Operator topOp = operators.peek().getOp();
                        if ((currentOp.isLeftAssociative() && currentOp.precedence() <= topOp.precedence())
                                || (!currentOp.isLeftAssociative() && currentOp.precedence() < topOp.precedence())) {
                            output.add(operators.pop());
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
                    boolean foundLParen = false;
                    while (!operators.isEmpty()) {
                        Token topToken = operators.pop();
                        if (topToken.getType() == TokenType.LPAREN) {
                            foundLParen = true;
                            break;
                        }
                        output.add(topToken);
                    }
                    if (!foundLParen) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }

        while (!operators.isEmpty()) {
            Token topToken = operators.pop();
            if (topToken.getType() == TokenType.LPAREN || topToken.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(topToken);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Malformed expression");
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                BigDecimal result = null;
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
                            throw new IllegalArgumentException("Division by zero at position " + token.getPosition());
                        }
                        result = divide(a, b);
                        break;
                }
                stack.push(result);
            } else {
                throw new IllegalArgumentException("Unexpected token type");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }
}