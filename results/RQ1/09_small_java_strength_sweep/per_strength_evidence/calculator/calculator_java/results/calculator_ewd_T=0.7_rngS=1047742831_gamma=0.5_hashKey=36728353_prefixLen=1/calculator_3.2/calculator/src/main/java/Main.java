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

    char symbol() { return symbol; }
    int precedence() { return precedence; }
    boolean isLeftAssociative() { return leftAssociative; }

    static Operator fromSymbol(char symbol) {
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
                throw new IllegalArgumentException("Invalid operator");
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
        this.value = null;
        this.op = Operator.fromSymbol(opSymbol);
        this.pos = pos;
    }

    Token(TokenType type, int pos) {
        this.type = type;
        this.value = null;
        this.op = null;
        this.pos = pos;
    }

    TokenType getType() { return type; }
    BigDecimal getValue() { return value; }
    Operator getOp() { return op; }
    int getPosition() { return pos; }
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
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5-3/2");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);
            if (Character.isDigit(c) || c == '.') {
                sb.append(c);
            } else {
                if (sb.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), pos - sb.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (pos - sb.length()));
                    }
                    sb.setLength(0);
                }
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        if (tokens.isEmpty() && c == '-') {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, pos));
                        } else if (!tokens.isEmpty() && tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN && c == '-') {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, pos));
                        } else if (!tokens.isEmpty() && isUnaryMinus(tokens.get(tokens.size() - 1), input.charAt(pos - 1))) {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, pos));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, c, pos));
                        }
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, pos));
                        break;
                    case ' ':
                        // ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + pos);
                }
            }
            pos++;
        }
        if (sb.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), pos - sb.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (pos - sb.length()));
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev.getType() == TokenType.LPAREN || (prev.getType() == TokenType.OPERATOR && !prev.getOp().isLeftAssociative());
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            if (token.getType() == TokenType.NUMBER) {
                output.add(token);
            } else if (token.getType() == TokenType.LPAREN) {
                operators.push(token);
            } else if (token.getType() == TokenType.RPAREN) {
                while (!operators.empty() && operators.peek().getType() != TokenType.LPAREN) {
                    output.add(operators.pop());
                }
                if (operators.empty() || operators.pop().getType() != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPosition());
                }
            } else if (token.getType() == TokenType.OPERATOR) {
                while (!operators.empty() && operators.peek().getType() == TokenType.OPERATOR) {
                    Token o2 = operators.peek();
                    if (!token.getOp().isLeftAssociative() && token.getOp().precedence() <= o2.getOp().precedence()
                            || token.getOp().isLeftAssociative() && token.getOp().precedence() < o2.getOp().precedence()) {
                        output.add(operators.pop());
                    } else {
                        break;
                    }
                }
                operators.push(token);
            } else {
                throw new IllegalArgumentException("Unexpected token type");
            }
        }

        while (!operators.empty()) {
            Token o = operators.pop();
            if (o.getType() == TokenType.LPAREN || o.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis");
            }
            output.add(o);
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
                    throw new IllegalArgumentException("Insufficient operands for operation at position " + token.getPosition());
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
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Too many operands after evaluation");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero error");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}