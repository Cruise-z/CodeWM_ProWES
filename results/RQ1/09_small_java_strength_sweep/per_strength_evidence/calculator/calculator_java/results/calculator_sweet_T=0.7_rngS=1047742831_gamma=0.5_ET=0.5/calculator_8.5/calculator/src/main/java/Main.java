import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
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
        return Collections.unmodifiableList(HISTORY);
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
        StringBuilder numberBuffer = new StringBuilder();
        Operator prevOper = null;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i));
                    numberBuffer.setLength(0);
                }
                if (Operator.isOperator(c)) {
                    Operator oper = Operator.valueOfSymbol(c);
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                        numberBuffer.append('-');
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, oper, i));
                        prevOper = oper;
                    }
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                    prevOper = null;
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                    prevOper = null;
                } else {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - 1));
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN && currentChar == '-';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQue = new ArrayList<>();
        Stack<Token> opStack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQue.add(token);
                    break;
                case OPERATOR:
                    while (!opStack.isEmpty() && opStack.peek().type == TokenType.OPERATOR &&
                            ((opStack.peek().op.precedence > token.op.precedence) ||
                                    (opStack.peek().op.precedence == token.op.precedence && token.op.leftAssociative))) {
                        outputQue.add(opStack.pop());
                    }
                    opStack.push(token);
                    break;
                case LPAREN:
                    opStack.push(token);
                    break;
                case RPAREN:
                    while (!opStack.isEmpty() && opStack.peek().type != TokenType.LPAREN) {
                        outputQue.add(opStack.pop());
                    }
                    if (opStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' at position " + token.pos);
                    }
                    opStack.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type + " at position " + token.pos);
            }
        }
        while (!opStack.isEmpty()) {
            Token remaining = opStack.pop();
            if (remaining.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: '(' at position " + remaining.pos);
            }
            outputQue.add(remaining);
        }
        return outputQue;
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
                        throw new IllegalArgumentException("Insufficient operands for operator '" + token.op.symbol + "' at position " + token.pos);
                    }
                    BigDecimal val2 = stack.pop();
                    BigDecimal val1 = stack.pop();
                    stack.push(token.op.apply(val1, val2));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type + " at position " + token.pos);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Expression resulted in invalid RPN");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true, BigDecimal::add),
        MINUS('-', 2, true, BigDecimal::subtract),
        MULTIPLY('*', 3, true, BigDecimal::multiply),
        DIVIDE('/', 3, true, Main::divide);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;
        private final ArithmeticOperation operation;

        Operator(char symbol, int precedence, boolean leftAssociative, ArithmeticOperation operation) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
            this.operation = operation;
        }

        public BigDecimal apply(BigDecimal a, BigDecimal b) {
            return operation.compute(a, b);
        }

        public static boolean isOperator(char c) {
            for (Operator o : Operator.values()) {
                if (o.symbol == c) {
                    return true;
                }
            }
            return false;
        }

        public static Operator valueOfSymbol(char s) {
            for (Operator o : Operator.values()) {
                if (o.symbol == s) {
                    return o;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol '" + s + "'");
        }
    }

    interface ArithmeticOperation {
        BigDecimal compute(BigDecimal a, BigDecimal b);
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }
}