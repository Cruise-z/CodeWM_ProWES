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
                        throw new IllegalArgumentException("Unexpected '.' in position " + i);
                    }
                    numberBuffer.append('.');
                    break;
                default:
                    if (Character.isDigit(ch)) {
                        numberBuffer.append(ch);
                    } else {
                        throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + i);
                    }
            }
        }
        if (numberBuffer.length() > 0) {
            addNumberToken(tokens, numberBuffer);
        }
        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, String input, int currentPos) {
        if (tokens.isEmpty()) {
            return true;
        }
        Token lastToken = tokens.get(tokens.size() - 1);
        return (lastToken.type == TokenType.OPERATOR || lastToken.type == TokenType.LPAREN)
                && (currentPos == input.length() - 1 || !Character.isDigit(input.charAt(currentPos + 1)));
    }

    private static void addToken(List<Token> tokens, TokenType type, Operator op, BigDecimal value, int pos) {
        tokens.add(new Token(type, op, value, pos));
    }

    private static void addNumberToken(List<Token> tokens, StringBuilder numberBuffer) {
        try {
            BigDecimal number = new BigDecimal(numberBuffer.toString());
            addToken(tokens, TokenType.NUMBER, null, number, -1);
            numberBuffer.setLength(0); // Reset buffer
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format: " + numberBuffer.toString());
        }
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
                    while (!operatorStack.isEmpty()) {
                        Token topToken = operatorStack.peek();
                        if (topToken.type == TokenType.OPERATOR &&
                                ((topToken.op.precedence > token.op.precedence) ||
                                 (topToken.op.precedence == token.op.precedence && topToken.op.leftAssociative))) {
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
                    while (!operatorStack.empty() && operatorStack.peek().type != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.empty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop(); // Pop '('
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }

        while (!operatorStack.empty()) {
            Token topToken = operatorStack.pop();
            if (topToken.type == TokenType.LPAREN || topToken.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(topToken);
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
                    BigDecimal b = popOperand(stack, token.pos);
                    BigDecimal a = popOperand(stack, token.pos);

                    BigDecimal result;
                    switch (token.op) {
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
                                throw new IllegalArgumentException("Division by zero");
                            }
                            result = divide(a, b);
                            break;
                        default:
                            throw new IllegalArgumentException("Unexpected operator: " + token.op);
                    }
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal popOperand(Stack<BigDecimal> stack, int pos) throws IllegalArgumentException {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Insufficient operands at position " + pos);
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
        final TokenType type;
        final Operator op;
        final BigDecimal value;
        final int pos;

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

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}