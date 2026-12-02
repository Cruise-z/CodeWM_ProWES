
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final Stack<BigDecimal> operandStack = new Stack<>();
    private static final Stack<Operator> operatorStack = new Stack<>();

    private static final List<String> HISTORY = new ArrayList<>();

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

        static Operator fromSymbol(char symbol) throws IllegalArgumentException {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator: " + symbol);
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }
    }

    static class Token {
        private final TokenType type;
        private BigDecimal value;
        private Operator op;
        private final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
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

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        String historyEntry = expr + " = " + result.toPlainString();
        HISTORY.add(historyEntry);
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo without I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-4/2");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        for (int i = 0; i < input.length(); ) {
            char c = input.charAt(i);
            switch (c) {
                case '+':
                case '-':
                case '*':
                case '/':
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.fromSymbol(c), i));
                    i++;
                    break;
                case '(':
                case ')':
                    tokens.add(new Token(isLParen(c) ? TokenType.LPAREN : TokenType.RPAREN, BigDecimal.ZERO, null, i));
                    i++;
                    break;
                case ' ':
                case '\t':
                    i++;
                    break;
                default:
                    if (Character.isDigit(c) || c == '.') {
                        StringBuilder sb = new StringBuilder();
                        boolean isDecimal = false;
                        while (i < input.length() && (Character.isDigit(input.charAt(i)) || (input.charAt(i) == '.' && !isDecimal))) {
                            char d = input.charAt(i++);
                            sb.append(d);
                            isDecimal = d == '.';
                        }
                        try {
                            BigDecimal value = new BigDecimal(sb.toString());
                            tokens.add(new Token(TokenType.NUMBER, value, null, i - sb.length()));
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException("Invalid number: " + sb.toString(), e);
                        }
                    } else if (isNegative(c, i - 1 > 0 ? tokens.get(tokens.size() - 1).getType() : null)) {
                        tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.MINUS, i - 1));
                        i++;
                    } else {
                        throw new IllegalArgumentException("Invalid character '" + c + "'");
                    }
            }
        }
        return tokens;
    }

    private static boolean isNegative(char c, TokenType previousTokenType) {
        return c == '-' && (previousTokenType == null || previousTokenType == TokenType.OPERATOR || previousTokenType == TokenType.LPAREN);
    }

    private static boolean isLParen(char c) {
        return c == '(';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        for (Token t : tokens) {
            switch (t.getType()) {
                case NUMBER:
                    operandStack.push(t.getValue());
                    break;
                case OPERATOR:
                    processOperator(t.getOp());
                    break;
                case LPAREN:
                    operatorStack.push(t.getOp());
                    break;
                case RPAREN:
                    popWhileNot(LPAREN);
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Operator current = operatorStack.pop();
            operandStack.push.applyTwoNumbers(current);
        }
        return Collections.emptyList();
    }

    private static void processOperator(Operator current) {
        while (!operatorStack.isEmpty()) {
            Operator top = operatorStack.peek();
            if (top.getPrecedence() < current.getPrecedence())
                break;
            else if (top.getPrecedence() == current.getPrecedence())
                if (current.isLeftAssociative()) break;
            operandStack.push.applyTwoNumbers(operatorStack.pop());
        }
        operatorStack.push(current);
    }

    private static void popWhileNot(TokenType type) throws IllegalArgumentException {
        while (!operatorStack.isEmpty()) {
            Operator top = operatorStack.pop();
            if (top.getSymbol() == type.symbol)
                break;
            operandStack.push.applyTwoNumbers(top);
        }
        operatorStack.pop(); // remove the LPAREN left behind
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        for (Token t : rpn) {
            switch (t.getType()) {
                case NUMBER:
                    operandStack.push(t.getValue());
                    break;
                case OPERATOR:
                    applyTwoNumbers(t.getOp());
                    break;
            }
        }
        return operandStack.pop();
    }

    private static void applyTwoNumbers(Operator op) {
        BigDecimal right = operandStack.pop(), left;
        if (op == Operator.MINUS)
            operandStack.push(left = operandStack.isEmpty() ? BigDecimal.ZERO.negate() : operandStack.pop(), right);
        else if (op == Operator.PLUS)
            operandStack.push(left = operandStack.isEmpty() ? BigDecimal.ZERO : operandStack.pop(), right);
        else if (op == Operator.MULTIPLY)
            operandStack.push(left = operandStack.pop(), right);
        else if (op == Operator.DIVIDE)
            operandStack.push(left = operandStack.pop(), divide(left, right));
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.equals(BigDecimal.ZERO)) throw new IllegalArgumentException("Division by zero");
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }
}