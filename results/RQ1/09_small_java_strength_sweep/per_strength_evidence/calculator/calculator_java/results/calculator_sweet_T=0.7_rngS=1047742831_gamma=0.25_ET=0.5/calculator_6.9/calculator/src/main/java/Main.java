import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final Stack<BigDecimal> operandStack = new Stack<>();
    private static final Stack<Token> operatorStack = new Stack<>();
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        // Tokenize the expression
        List<Token> tokens = tokenize(expr);
        // Convert tokens to Reverse Polish Notation
        List<Token> rpn = toRPN(tokens);
        // Evaluate the RPN expression
        BigDecimal result = evalRPN(rpn);
        // Record the history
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
        // Example deterministic evaluations that do not produce IO or side effects
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-2/2");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        for (int i = 0; i < input.length(); ) {
            char currentChar = input.charAt(i);
            switch (currentChar) {
                case '+':
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.PLUS, i));
                    i++;
                    break;
                case '-':
                    // Check if unary minus
                    boolean isUnary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), i < input.length() - 1 ? input.charAt(i + 1) : '\0');
                    if (isUnary) {
                        tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.MINUS, i));
                        i++; // Consume '2'
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.MINUS, i));
                        i++;
                    }
                    break;
                case '*':
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.MULTIPLY, i));
                    i++;
                    break;
                case '/':
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.DIVIDE, i));
                    i++;
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, i));
                    i++;
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, BigDecimal.ZERO, null, i));
                    i++;
                    break;
                case ' ':
                    i++;
                    break;
                default:
                    // It's a number
                    sb = new StringBuilder();
                    while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                        sb.append(input.charAt(i));
                        i++;
                    }
                    try {
                        BigDecimal value = new BigDecimal(sb.toString());
                        tokens.add(new Token(TokenType.NUMBER, value, null, i - sb.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + sb.toString(), e);
                    }
                    break;
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (((token.op == Operator.PLUS || token.op == Operator.MINUS) ||
                                (o2.op == Operator.PLUS || o2.op == Operator.MINUS || o2.op == Operator.MULTIPLY || o2.op == Operator.DIVIDE)) &&
                                !o2.equals(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, 0))) {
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
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.pop();
                        if (o2.equals(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, 0))) {
                            break;
                        }
                        outputQueue.add(o2);
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: no matching open parenthesis", token.pos);
                    }
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.equals(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, 0))) {
                throw new IllegalArgumentException("Mismatched parentheses: no matching close parenthesis", o2.pos);
            }
            outputQueue.add(o2);
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operandStack.push(token.value);
                    break;
                case OPERATOR:
                    if (operandStack.size() < 2) {
                        throw new IllegalArgumentException("Invalid arithmetic operation", token.pos);
                    }
                    BigDecimal b = operandStack.pop();
                    BigDecimal a = operandStack.pop();
                    switch (token.op) {
                        case PLUS:
                            operandStack.push(a.add(b));
                            break;
                        case MINUS:
                            operandStack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            operandStack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            operandStack.push(divide(a, b));
                            break;
                    }
                    break;
            }
        }
        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid arithmetic expression;
        }
        return operandStack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char nextChar) {
        // Check if unary minus should be assumed
        return prev == null || (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN && nextChar != '\0' && Character.isDigit(nextChar));
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero", -1);
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }

    static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        @Override
        public boolean equals(Object obj) {
            if (obj instanceof Token) {
                Token o = (Token) obj;
                return this.type == o.type && ((this.op == null && o.op == null) || (this.op != null && this.op == o.op));
            }
            return false;
        }
    }
}