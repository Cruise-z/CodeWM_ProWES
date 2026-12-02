import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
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
        // Deterministic demo evaluating fixed expressions (no I/O)
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int pos = 0; pos < input.length(); pos++) {
            char ch = input.charAt(pos);
            switch (ch) {
                case '+':
                case '-':
                case '*':
                case '/':
                    addNumberIfPresent(numberBuffer, tokens, pos);
                    char prevChar = pos > 0 ? input.charAt(pos - 1) : '\0';
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.fromSymbol(ch), isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), prevChar, ch) ? Operator.MINUS : null, pos));
                    break;
                case '(':
                case ')':
                    addNumberIfPresent(numberBuffer, tokens, pos);
                    tokens.add(new Token(isOpeningParen(ch) ? TokenType.LPAREN : TokenType.RPAREN, null, null, null, pos));
                    break;
                case ' ':
                    addNumberIfPresent(numberBuffer, tokens, pos);
                    break;
                default:
                    if (Character.isDigit(ch) || ch == '.') {
                        numberBuffer.append(ch);
                    } else {
                        throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                    }
            }
        }
        addNumberIfPresent(numberBuffer, tokens, input.length());
        return tokens;
    }

    private static void addNumberIfPresent(StringBuilder numberBuffer, List<Token> tokens, int pos) throws IllegalArgumentException {
        if (numberBuffer.length() > 0) {
            try {
                BigDecimal value = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, value, null, null, pos - numberBuffer.length()));
                numberBuffer.setLength(0);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (pos - numberBuffer.length()), e);
            }
        }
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
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.type != TokenType.OPERATOR) break;
                        if ((o2.op.leftAssociative && o2.op.precedence <= token.op.precedence)
                                || (o2.op.precedence < token.op.precedence)) {
                            break;
                        }
                        outputQueue.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.pop();
                        if (o2.type == TokenType.LPAREN) break;
                        if (o2.type != TokenType.OPERATOR) {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                        outputQueue.add(o2);
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(o2);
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
                        throw new IllegalArgumentException("Malformed expression");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(applyOperator(a, b, token.op));
                    break;
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, char prevChar, char currentChar) {
        return currentChar == '-' && (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN || isOpeningParen(prevChar));
    }

    private static boolean isOpeningParen(char ch) {
        return ch == '(';
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, Operator unaryOpOverride, int pos) {
            this.type = type;
            this.value = value;
            this.op = (unaryOpOverride != null) ? unaryOpOverride : op;
            this.pos = pos;
        }
    }

    private static enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private static enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator fromSymbol(char symbol) throws IllegalArgumentException {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol '" + symbol + "'");
        }
    }
}