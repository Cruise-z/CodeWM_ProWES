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
        return (prev == null || prev.type != TokenType.NUMBER) && current == '-';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        int position = -1;
        while (++position < tokens.size()) {
            Token token = tokens.get(position);
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                        Token opTopStack = stack.peek();
                        if ((token.op.leftAssociative && token.op.precedence <= opTopStack.op.precedence) ||
                            token.op.precedence < opTopStack.op.precedence) {
                            outputQueue.add(stack.pop());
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
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        if (stack.peek().type == TokenType.OPERATOR) {
                            outputQueue.add(stack.pop());
                        } else {
                            throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                        }
                    }
                    if (stack.isEmpty() || stack.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                    break;
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN || stack.peek().type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis");
            }
            outputQueue.add(stack.pop());
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    BigDecimal operand2 = stack.pop();
                    BigDecimal operand1 = stack.pop();
                    BigDecimal result = applyOperation(operand1, operand2, token.op);
                    stack.push(result);
                    break;
            }
        }
        return stack.pop();
    }

    private static BigDecimal applyOperation(BigDecimal a, BigDecimal b, Operator operator) {
        switch (operator) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            case NEGATE:
                return a.negate();
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + operator);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static final class Token {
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

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true),
        NEGATE('-', 2, false);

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