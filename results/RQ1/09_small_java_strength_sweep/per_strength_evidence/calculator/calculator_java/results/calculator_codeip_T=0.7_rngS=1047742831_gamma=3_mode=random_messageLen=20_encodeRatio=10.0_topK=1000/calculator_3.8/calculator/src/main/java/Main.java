
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    // Public API methods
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

    // Runtime entry point
    public static void main(String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("-5+3");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
            e.printStackTrace();
        }
    }

    // Helper methods for tokenization
    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        Operator currentOp = null;
        Token previousToken = null;
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                numberBuilder.append(ch);
                continue;
            }

            if (numberBuilder.length() > 0) {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString())));
                numberBuilder.setLength(0);
                previousToken = tokens.get(tokens.size() - 1);
            }

            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                currentOp = Operator.forSymbol(ch);

                Token unaryToken = new Token(currentOp, null);

                if (isUnaryMinus(previousToken, ch)) {
                    unaryToken.unary = true;
                }

                tokens.add(unaryToken);
                previousToken = tokens.get(tokens.size() - 1);
                continue;
            }

            if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null));
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null));
            } else {
                throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + i);
            }
        }

        if (numberBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString())));
        }

        validate(tokens);
        return tokens;
    }

    private static boolean isUnaryMinus(Token prevToken, char ch) {
        return (ch == '-') &&
               (prevToken == null || prevToken.getType() != TokenType.NUMBER &&
                prevToken.getType() != TokenType.RPAREN &&
                !isUnaryMinusOperator(prevToken.getOperator()) ||
                prevToken.getType() == TokenType.LPAREN &&
                prevToken.getType() != TokenType.RPAREN &&
                !isUnaryMinusOperator(prevToken.getOperator()));
    }

    private static boolean isUnaryMinusOperator(Operator op) {
        return op != null && op == Operator.MINUS;
    }

    // Helper method for shunting yard parsing
    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Deque<Token> operatorStack = new ArrayDeque<>();

        for (Token token : tokens) {
            if (token.getType() == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.getType() == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.getType() == TokenType.RPAREN) {
                while (!operatorStack.isEmpty() && operatorStack.peek().getType() != TokenType.LPAREN) {
                    outputQueue.add(operatorStack.pop());
                }
                operatorStack.pop();
            } else if (token.getType() == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty() &&
                       ((operatorStack.peek().getType() != TokenType.LPAREN &&
                         operatorStack.peek().getOperator().getPrecedence() > token.getOperator().getPrecedence()) ||
                        (operatorStack.peek().getType() != TokenType.LPAREN &&
                         operatorStack.peek().getOperator().getPrecedence() == token.getOperator().getPrecedence() &&
                         token.getOperator().isLeftAssociative()))) {
                    outputQueue.add(operatorStack.pop());
                }
                operatorStack.push(token);
            }
        }

        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().getType() == TokenType.LPAREN ||
                operatorStack.peek().getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(operatorStack.pop());
        }

        return outputQueue;
    }

    // Helper method for evaluating RPN expression
    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Deque<BigDecimal> stack = new ArrayDeque<>();

        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR && !token.unary) {
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                stack.push(token.getOperator().operate(a, b));
            }
        }

        return stack.pop();
    }

    // Helper method for division
    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    // Validation method
    private static void validate(List<Token> tokens) throws IllegalArgumentException {
        for (Token token : tokens) {
            if (token.getValue() != null && token.getValue().toPlainString().matches("\\d+\\.\\d+\\.\\d+")) {
                throw new IllegalArgumentException("Invalid number format: " + token.getValue().toPlainString());
            }
        }
        // Additional checks can be added here as needed
    }

    // Nested classes
    private static class Token {
        private final TokenType type;
        private BigDecimal value;
        private Operator op;
        private boolean unary;

        public Token(TokenType type, BigDecimal value) {
            this.type = type;
            if (type == TokenType.NUMBER) {
                this.value = value;
            }
        }

        public Token(Operator op, BigDecimal ignoredValue) {
            this.type = TokenType.OPERATOR;
            this.op = op;
            if (type == TokenType.NUMBER) {
                this.value = value;
            }
        }

        public BigDecimal getValue() throws IllegalArgumentException {
            if (type != TokenType.NUMBER) {
                throw new IllegalArgumentException("Attempted to get a non-number's value.");
            }
            return value;
        }

        public boolean unary(boolean unary) {
            this.unary = unary;
            return unary;
        }

        public boolean unary() {
            return unary;
        }

        public TokenType getType() {
            return type;
        }

        public Operator getOperator() throws IllegalArgumentException {
            if (type != TokenType.OPERATOR) {
                throw new IllegalArgumentException("Attempted to get an operator from a non-operator token.");
            }
            return op;
        }

        @Override
        public String toString() {
            if (type == TokenType.NUMBER) {
                return value.toPlainString();
            }
            if (type == TokenType.LPAREN) {
                return "(";
            }
            if (type == TokenType.RPAREN) {
                return ")";
            }
            if (type == TokenType.OPERATOR && unary) {
                return "-";
            }
            if (type == TokenType.OPERATOR && !unary) {
                return op.toString();
            }
            return "";
        }
    }

    private enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        private static final Map<Character, Operator> symbolToOpMap = new HashMap<>();
        private static final Map<String, Operator> strToOpMap = new HashMap<>();
        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
            symbolToOpMap.put(symbol, this);
            strToOpMap.put(name(), this);
        }

        public static Operator forSymbol(char symbol) throws IllegalArgumentException {
            Operator result = symbolToOpMap.get(symbol);
            if (result == null) {
                throw new IllegalArgumentException("Invalid operator '" + symbol + "'");
            }
            return result;
        }

        public static Operator forStr(String name) throws IllegalArgumentException {
            Operator result = strToOpMap.get(name.toUpperCase());
            if (result == null) {
                throw new IllegalArgumentException("Invalid operator '" + name + "'");
            }
            return result;
        }

        public char getSymbol() {
            return symbol;
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }

        public BigDecimal operate(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
            switch (this) {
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
                    throw new UnsupportedOperationException("Operator not implemented");
            }
        }

        @Override
        public String toString() {
            return String.valueOf(this.symbol);
        }
    }
}