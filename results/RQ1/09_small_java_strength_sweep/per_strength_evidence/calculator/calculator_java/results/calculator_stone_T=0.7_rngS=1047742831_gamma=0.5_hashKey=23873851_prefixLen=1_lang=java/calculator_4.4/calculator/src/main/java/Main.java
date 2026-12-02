import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);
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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5/0");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int position = 0;
        StringBuilder numberBuffer = new StringBuilder();

        while (position < input.length()) {
            char current = input.charAt(position);

            if (Character.isWhitespace(current)) {
                position++;
                continue;
            }

            if (numberBuffer.length() > 0 && !Character.isDigit(current) && current != '.') {
                try {
                    BigDecimal numberValue = new BigDecimal(numberBuffer.toString(), MC);
                    tokens.add(new Token(TokenType.NUMBER, numberValue));
                    numberBuffer.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + position, e);
                }
            }

            switch (current) {
                case '+':
                    if (isUnaryMinus(tokens, position, input)) {
                        numberBuffer.append('-');
                    } else {
                        tokens.add(new Token(Operator.PLUS, position));
                    }
                    break;
                case '-':
                    if (isUnaryMinus(tokens, position, input)) {
                        numberBuffer.append('-');
                    } else {
                        tokens.add(new Token(Operator.MINUS, position));
                    }
                    break;
                case '*':
                    tokens.add(new Token(Operator.MULTIPLY, position));
                    break;
                case '/':
                    tokens.add(new Token(Operator.DIVIDE, position));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, position));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, position));
                    break;
                case '0': case '1': case '2': case '3': case '4':
                case '5': case '6': case '7': case '8': case '9':
                case '.':
                    numberBuffer.append(current);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected character at position " + position + ": " + current);
            }
            position++;
        }

        if (numberBuffer.length() > 0) {
            try {
                BigDecimal numberValue = new BigDecimal(numberBuffer.toString(), MC);
                tokens.add(new Token(TokenType.NUMBER, numberValue));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + position, e);
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, int position, String input) {
        if (position == 0) return true;
        char prevChar = input.charAt(position - 1);
        if (!Character.isDigit(prevChar) && prevChar != '.') {
            if (prevChar == '(' || tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR) {
                return true;
            }
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR) {
                        Token top = stack.peek();
                        if ((top.getOp().getPrecedence() > token.getOp().getPrecedence()) ||
                            (top.getOp().getPrecedence() == token.getOp().getPrecedence() && token.getOp().getLeftAssociative())) {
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
                    while (!stack.isEmpty() && stack.peek().getType() != TokenType.LPAREN) {
                        Token top = stack.pop();
                        outputQueue.add(top);
                    }
                    if (stack.isEmpty() || stack.pop().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPos());
                    }
                    break;
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.getType() == TokenType.LPAREN || top.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis");
            }
            outputQueue.add(top);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        
        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Malformed expression: insufficient values for operation at " + token.getPos());
                    }
                    BigDecimal second = stack.pop();
                    BigDecimal first = stack.pop();
                    BigDecimal result = null;
                    switch (token.getOp()) {
                        case PLUS:
                            result = first.add(second);
                            break;
                        case MINUS:
                            result = first.subtract(second);
                            break;
                        case MULTIPLY:
                            result = first.multiply(second);
                            break;
                        case DIVIDE:
                            if (second.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.getPos());
                            }
                            result = divide(first, second);
                            break;
                    }
                    stack.push(result);
                    break;
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: too many values remaining after evaluation");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public char getSymbol() {
            return symbol;
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean getLeftAssociative() {
            return leftAssociative;
        }

        static Operator fromChar(char symbol) {
            for (Operator op : values()) {
                if (op.getSymbol() == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("No valid operator found for symbol: " + symbol);
        }
    }

    private static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        public Token(TokenType type, int pos) {
            this.type = type;
            this.value = null;
            this.op = null;
            this.pos = pos;
        }

        public Token(TokenType type, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = -1;
        }

        public Token(Operator op, int pos) {
            this.type = TokenType.OPERATOR;
            this.value = null;
            this.op = op;
            this.pos = pos;
        }

        public TokenType getType() {
            return type;
        }

        public BigDecimal getValue() {
            return value;
        }

        public Operator getOp() {
            return op;
        }

        public int getPos() {
            return pos;
        }
    }
}