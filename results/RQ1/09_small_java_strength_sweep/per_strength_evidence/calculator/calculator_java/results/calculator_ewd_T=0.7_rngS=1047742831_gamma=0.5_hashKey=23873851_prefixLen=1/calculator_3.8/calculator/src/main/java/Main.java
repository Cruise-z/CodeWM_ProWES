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
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), current, position, input)) {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, position));
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, operator, position));
                    }
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, position));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, position));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected character at position " + position);
            }
            position++;
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char current, int position, String input) {
        if (prev == null) {
            return true;
        }
        switch (prev.type) {
            case OPERATOR:
                return prev.op != Operator.CLOSE;
            case LPAREN:
                return true;
            default:
                return false;
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && (stack.peek().type == TokenType.OPERATOR)
                           && (((stack.peek().op.leftAssociative && (stack.peek().op.precedence >= token.op.precedence))
                            || ((stack.peek().op.precedence > token.op.precedence)))) {
                        Token op = stack.pop();
                        if (op.op != Operator.OPEN && op.op != Operator.CLOSE) {
                            outputQueue.add(op);
                        }
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(new Token(TokenType.OPERATOR, null, Operator.OPEN, token.pos));
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && (stack.peek().op != Operator.OPEN)) {
                        Token op = stack.pop();
                        if (op.op != Operator.OPEN && op.op != Operator.CLOSE) {
                            outputQueue.add(op);
                        } else {
                            throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                        }
                    }
                    stack.pop(); // pop left parenthesis
                    if (stack.peek().type == TokenType.OPERATOR && (stack.peek().op == Operator.SIN || stack.peek().op == Operator.COS)) {
                        Token op = stack.pop();
                        if (op.op != Operator.OPEN && op.op != Operator.CLOSE) {
                            outputQueue.add(op);
                        }
                    }
                    break;
            }
        }
        while (!stack.isEmpty()) {
            Token token = stack.pop();
            if (token.type == TokenType.OPERATOR) {
                if (token.op != Operator.OPEN && token.op != Operator.CLOSE) {
                    outputQueue.add(token);
                } else {
                    throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                }
            }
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
                        throw new IllegalArgumentException("Missing operand before operator");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op) {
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
                    break;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of input");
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
        public TokenType type;
        public BigDecimal value;
        public Operator op;
        public int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
        OPEN('(', 0, false),
        CLOSE(')', 0, false);

        public char symbol;
        public int precedence;
        public boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public static Operator fromSymbol(char symbol) {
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