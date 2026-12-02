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
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                Operator op = Operator.fromChar(c);
                boolean unaryMinus = isUnaryMinus(tokens, c, i);
                if (op == Operator.MINUS && unaryMinus) {
                    StringBuilder numberBuilder = new StringBuilder("-");
                    i++;
                    while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                        numberBuilder.append(input.charAt(i));
                        i++;
                    }
                    BigDecimal value = new BigDecimal(numberBuilder.toString());
                    tokens.add(new Token(TokenType.NUMBER, value, i - numberBuilder.length()));
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, op, i));
                    i++;
                }
            } else if (c == '(' || c == ')') {
                TokenType type = (c == '(') ? TokenType.LPAREN : TokenType.RPAREN;
                tokens.add(new Token(type, null, i));
                i++;
            } else if (Character.isDigit(c) || c == '.') {
                StringBuilder numberBuilder = new StringBuilder();
                while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                    numberBuilder.append(input.charAt(i));
                    i++;
                }
                BigDecimal value = new BigDecimal(numberBuilder.toString());
                tokens.add(new Token(TokenType.NUMBER, value, i - numberBuilder.length()));
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + i);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar, int currentPos) {
        if (currentChar != '-') {
            return false;
        }
        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN
                || tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        int i = 0;
        while (i < tokens.size()) {
            Token token = tokens.get(i);
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR) {
                        Token top = stack.peek();
                        if ((top.getOp().getPrecedence() > token.getOp().getPrecedence()) ||
                                (top.getOp().getPrecedence() == token.getOp().getPrecedence() && token.getOp().isLeftAssociative())) {
                            output.add(stack.pop());
                        } else {
                            break;
                        }
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().getType() != TokenType.LPAREN) {
                        output.add(stack.pop());
                    }
                    if (stack.isEmpty() || stack.pop().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
            i++;
        }
        while (!stack.isEmpty()) {
            if (stack.peek().getType() == TokenType.LPAREN || stack.peek().getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(stack.pop());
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
                        throw new IllegalArgumentException("Malformed expression: insufficient operands for operation at position " + token.getPos());
                    }
                    BigDecimal operand2 = stack.pop();
                    BigDecimal operand1 = stack.pop();
                    BigDecimal result = switch (token.getOp()) {
                        case PLUS -> operand1.add(operand2);
                        case MINUS -> operand1.subtract(operand2);
                        case MULTIPLY -> operand1.multiply(operand2);
                        case DIVIDE -> divide(operand1, operand2);
                    };
                    stack.push(result);
                    break;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: too many operands");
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