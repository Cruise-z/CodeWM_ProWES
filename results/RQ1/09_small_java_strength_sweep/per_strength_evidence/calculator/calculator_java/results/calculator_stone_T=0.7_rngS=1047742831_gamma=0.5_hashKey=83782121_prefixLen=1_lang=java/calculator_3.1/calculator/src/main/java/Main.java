import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid expression: " + e.getMessage());
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo: evaluate some fixed expressions
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (numberBuffer.length() > 0) {
                if (!Character.isDigit(ch) && ch != '.') {
                    addNumberToken(tokens, numberBuffer);
                } else if (ch == '.' && numberBuffer.indexOf(".") >= 0) {
                    throw new IllegalArgumentException("Multiple decimal points in number");
                }
            }
            switch (ch) {
                case '+':
                    addToken(tokens, TokenType.OPERATOR, Operator.PLUS, null, i);
                    break;
                case '-':
                    if (isUnaryMinus(tokens, input, i)) {
                        throw new IllegalArgumentException("Unary minus is not supported");
                    }
                    addToken(tokens, TokenType.OPERATOR, Operator.MINUS, null, i);
                    break;
                case '*':
                    addToken(tokens, TokenType.OPERATOR, Operator.MULTIPLY, null, i);
                    break;
                case '/':
                    addToken(tokens, TokenType.OPERATOR, Operator.DIVIDE, null, i);
                    break;
                case '(':
                    addToken(tokens, TokenType.LPAREN, null, null, i);
                    break;
                case ')':
                    addToken(tokens, TokenType.RPAREN, null, null, i);
                    break;
                case '.':
                    if (numberBuffer.length() == 0) {
                        throw new IllegalArgumentException("Unexpected decimal point");
                    }
                    numberBuffer.append('.');
                    break;
                default:
                    if (Character.isDigit(ch)) {
                        numberBuffer.append(ch);
                    } else {
                        throw new IllegalArgumentException("Unexpected character '" + ch + "'");
                    }
            }
        }
        if (numberBuffer.length() > 0) {
            addNumberToken(tokens, numberBuffer);
        }
        return tokens;
    }

    private static void addNumberToken(List<Token> tokens, StringBuilder numberBuffer) {
        try {
            BigDecimal number = new BigDecimal(numberBuffer.toString());
            addToken(tokens, TokenType.NUMBER, null, number, -1);
            numberBuffer.setLength(0); // clear buffer
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format", e);
        }
    }

    private static void addToken(List<Token> tokens, TokenType type, Operator op, BigDecimal value, int pos) {
        tokens.add(new Token(type, op, value, pos));
    }

    private static boolean isUnaryMinus(List<Token> tokens, String input, int index) {
        if (index == 0) {
            return true;
        }
        Token previousToken = tokens.get(tokens.size() - 1);
        return previousToken.type == TokenType.OPERATOR ||
               previousToken.type == TokenType.LPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> operatorStack = new Stack<>();
        List<Token> outputQueue = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() &&
                           operatorStack.peek().type == TokenType.OPERATOR &&
                           ((token.op.precedence < operatorStack.peek().op.precedence) ||
                            (token.op.precedence == operatorStack.peek().op.precedence && token.op.leftAssociative))) {
                        outputQueue.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in toRPN");
            }
        }
        while (!operatorStack.isEmpty()) {
            Token top = operatorStack.pop();
            if (top.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(top);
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
                        throw new IllegalArgumentException("Insufficient operands for operator");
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
                    throw new IllegalArgumentException("Unexpected token type in evalRPN");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
        TokenType type;
        Operator op;
        BigDecimal value;
        int pos;

        Token(TokenType type, Operator op, BigDecimal value, int pos) {
            this.type = type;
            this.op = op;
            this.value = value;
            this.pos = pos;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}