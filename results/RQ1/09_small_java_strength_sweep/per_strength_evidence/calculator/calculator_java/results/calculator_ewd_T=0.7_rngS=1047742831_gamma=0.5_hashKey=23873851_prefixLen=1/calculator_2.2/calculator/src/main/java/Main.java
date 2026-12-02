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
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
                continue;
            }
            if (Character.isDigit(currentChar) || currentChar == '.') {
                int startPos = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                try {
                    BigDecimal number = new BigDecimal(input.substring(startPos, pos));
                    tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos);
                }
                continue;
            }
            if (currentChar == '+' || currentChar == '-' || currentChar == '*' || currentChar == '/') {
                Operator operator = Operator.fromSymbol(currentChar);
                boolean unaryMinus = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar);
                if (unaryMinus) {
                    if (currentChar != '-') {
                        throw new IllegalArgumentException("Only unary minus is supported at position " + pos);
                    }
                    int startPos = pos;
                    pos++;
                    while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                        pos++;
                    }
                    try {
                        BigDecimal number = new BigDecimal(input.substring(startPos, pos)).negate();
                        tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + startPos);
                    }
                    continue;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, operator, pos));
                pos++;
                continue;
            }
            if (currentChar == '(' || currentChar == ')') {
                TokenType type = currentChar == '(' ? TokenType.LPAREN : TokenType.RPAREN;
                tokens.add(new Token(type, null, null, pos));
                pos++;
                continue;
            }
            throw new IllegalArgumentException("Invalid character at position " + pos);
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN) && currentChar == '-';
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR) {
                        Token top = operatorStack.peek();
                        if ((top.op.leftAssociative && top.op.precedence >= token.op.precedence) ||
                            (!top.op.leftAssociative && top.op.precedence > token.op.precedence)) {
                            operatorStack.pop();
                            outputQueue.add(top);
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        Token top = operatorStack.pop();
                        outputQueue.add(top);
                    }
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop();
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token top = operatorStack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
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
                        throw new IllegalArgumentException("Insufficient operands for operation at position " + token.pos);
                    }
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
                        default:
                            throw new IllegalArgumentException("Unknown operator at position " + token.pos);
                    }
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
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

    private static class Token {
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
        DIVIDE('/', 3, true);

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
                    throw new IllegalArgumentException("Unknown operator symbol: " + symbol);
            }
        }
    }
}