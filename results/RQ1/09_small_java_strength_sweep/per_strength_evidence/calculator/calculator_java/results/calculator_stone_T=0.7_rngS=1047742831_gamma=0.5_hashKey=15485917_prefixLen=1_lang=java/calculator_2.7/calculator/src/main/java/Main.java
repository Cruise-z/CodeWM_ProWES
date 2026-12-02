import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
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

    private static final Map<Character, Operator> operatorMap = new EnumMap<>(Operator.class);

    static {
        for (Operator op : Operator.values()) {
            operatorMap.put(op.symbol, op);
        }
    }

    public static Operator fromChar(char c) {
        return operatorMap.get(c);
    }
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    public Token(TokenType type, BigDecimal value, Operator op, int pos) {
        this.type = type;
        this.value = value;
        this.op = op;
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

    public int getPos() {
        return pos;
    }
}

public class Main {
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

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
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5-3/2");
        } catch (IllegalArgumentException e) {
            // Expected errors should be handled gracefully
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char ch = input.charAt(position);
            if (Character.isWhitespace(ch)) {
                position++;
                continue;
            }
            if (Character.isDigit(ch) || ch == '.') {
                number.append(ch);
            } else {
                if (number.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, position - number.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + (position - number.length()), e);
                    }
                    number.setLength(0);
                }
                switch (ch) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Token previousToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                        if (ch == '-' && (previousToken == null || previousToken.getType() != TokenType.NUMBER && previousToken.getType() != TokenType.RPAREN)) {
                            // Unary minus
                            if (isUnaryMinus(previousToken, ch)) {
                                number.append('-');
                            } else {
                                tokens.add(new Token(TokenType.OPERATOR, null, Operator.fromChar(ch), position));
                            }
                            break;
                        }
                    case '(':
                    case ')':
                        tokens.add(new Token((ch == '(' ? TokenType.LPAREN : TokenType.RPAREN), null, null, position));
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character '" + ch + "' at position " + position);
                }
            }
            position++;
        }

        if (number.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, position - number.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (position - number.length()), e);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        int position = 0;

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && operators.peek().getType() == TokenType.OPERATOR) {
                        Token o2 = operators.peek();
                        if ((token.getOp().isLeftAssociative() && token.getOp().getPrecedence() <= o2.getOp().getPrecedence()) ||
                            token.getOp().getPrecedence() < o2.getOp().getPrecedence()) {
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
                    while (!operators.isEmpty() && operators.peek().getType() != TokenType.LPAREN) {
                        output.add(operators.pop());
                    }
                    if (operators.isEmpty() || operators.peek().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + position);
                    }
                    operators.pop(); // Discard the '('
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + position);
            }
            position++;
        }

        while (!operators.isEmpty()) {
            if (operators.peek().getType() == TokenType.LPAREN || operators.peek().getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + position);
            }
            output.add(operators.pop());
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Malformed expression: insufficient operands for operator " + token.getOp().getSymbol() + " at position " + token.getPos());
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
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.getPos());
                            }
                            stack.push(divide(a, b));
                            break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN evaluation at position " + token.getPos());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: too many operands");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || (prev.getType() != TokenType.NUMBER && prev.getType() != TokenType.RPAREN))
                && currentChar == '-';
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }
}