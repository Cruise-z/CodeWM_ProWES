import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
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
        // Deterministic demo evaluates fixed expressions (no I/O)
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int position = 0;
        while (position < input.length()) {
            char current = input.charAt(position);
            if (Character.isWhitespace(current)) {
                position++;
                continue;
            }
            if (Character.isDigit(current) || current == '.') {
                int startPos = position;
                while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                    position++;
                }
                try {
                    BigDecimal value = new BigDecimal(input.substring(startPos, position));
                    tokens.add(new Token(TokenType.NUMBER, value, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos, e);
                }
                continue;
            }
            switch (current) {
                case '+':
                case '-':
                case '*':
                case '/':
                    Operator operator = Operator.fromSymbol(current);
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), current)) {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.NEGATE, position));
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, operator, position));
                    }
                    position++;
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, position));
                    position++;
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, position));
                    position++;
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected character at position " + position);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char current) {
        return current == '-' && (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR &&
                           ((token.op.leftAssociative && token.op.precedence <= operatorStack.peek().op.precedence) ||
                            token.op.precedence < operatorStack.peek().op.precedence)) {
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
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                    operatorStack.pop(); // Pop left parenthesis
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token op = operatorStack.pop();
            if (op.type == TokenType.LPAREN || op.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + op.pos);
            }
            outputQueue.add(op);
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
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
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
                            result = divide(a, b);
                            break;
                        case NEGATE:
                            result = b.negate();
                            stack.push(a); // Push back the operand
                            break;
                        default:
                            throw new UnsupportedOperationException("Unexpected operator");
                    }
                    stack.push(result);
                    break;
                default:
                    throw new UnsupportedOperationException("Unexpected token type in RPN");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: too few or too many values in the expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    static enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    static enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true),
        NEGATE('-', 4, false);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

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
                    throw new IllegalArgumentException("Unexpected operator symbol: " + symbol);
            }
        }
    }
}