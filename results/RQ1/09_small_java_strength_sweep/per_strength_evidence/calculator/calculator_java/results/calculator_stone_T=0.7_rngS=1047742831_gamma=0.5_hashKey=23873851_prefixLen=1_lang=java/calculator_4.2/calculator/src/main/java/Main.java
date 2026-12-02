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
        StringBuilder numberBuffer = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char current = input.charAt(position);

            if (Character.isWhitespace(current)) {
                position++;
                continue;
            }

            if (numberBuffer.length() > 0 && !Character.isDigit(current) && current != '.') {
                try {
                    BigDecimal number = new BigDecimal(numberBuffer.toString(), MC);
                    tokens.add(new Token(TokenType.NUMBER, number, null, position));
                    numberBuffer.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + position, e);
                }
            }

            if (current == '+' || current == '-' || current == '*' || current == '/') {
                Operator operator = Operator.fromSymbol(current, position, tokens);
                tokens.add(new Token(TokenType.OPERATOR, null, operator, position));
                position++;
            } else if (current == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, position));
                position++;
            } else if (current == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, position));
                position++;
            } else if (Character.isDigit(current) || current == '.') {
                numberBuffer.append(current);
                position++;
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + position);
            }
        }

        if (numberBuffer.length() > 0) {
            try {
                BigDecimal number = new BigDecimal(numberBuffer.toString(), MC);
                tokens.add(new Token(TokenType.NUMBER, number, null, position));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at end of input", e);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        int lastNonWhitespacePos = -1;

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            TokenType type = token.type;
            int currentPos = token.pos;

            if (type == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (type == TokenType.OPERATOR) {
                Operator currentOperator = token.op;
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                    Operator peekedOperator = stack.peek().op;
                    if ((currentOperator.isLeftAssociative() && currentOperator.getPrecedence() <= peekedOperator.getPrecedence()) ||
                        currentOperator.getPrecedence() < peekedOperator.getPrecedence()) {
                        outputQueue.add(stack.pop());
                    } else {
                        break;
                    }
                }
                stack.push(token);
            } else if (type == TokenType.LPAREN) {
                stack.push(token);
            } else if (type == TokenType.RPAREN) {
                boolean hasMatchingLParen = false;
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    outputQueue.add(stack.pop());
                    hasMatchingLParen = true;
                }
                if (stack.isEmpty() || stack.pop().type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parenthesis near position " + currentPos);
                }
            }
            if (type != TokenType.OPERATOR && type != TokenType.LPAREN && type != TokenType.RPAREN) {
                lastNonWhitespacePos = currentPos;
            }
        }

        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN || stack.peek().type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis near position " + lastNonWhitespacePos);
            }
            outputQueue.add(stack.pop());
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for operation at position " + token.pos);
                }
                BigDecimal operand2 = stack.pop();
                BigDecimal operand1 = stack.pop();
                BigDecimal result = applyOperation(operand1, operand2, token.op, token.pos);
                stack.push(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected state: too many operands remain after evaluation.");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char current) {
        if (prev == null) {
            return current == '-';
        }
        switch (prev.type) {
            case OPERATOR:
                return prev.op == Operator.MINUS;
            case LPAREN:
                return current == '-';
            default:
                return false;
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Attempted to divide by zero");
        }
        return a.divide(b, MC);
    }

    private static BigDecimal applyOperation(BigDecimal a, BigDecimal b, Operator op, int position) {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unexpected operator encountered at position " + position);
        }
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    enum Operator {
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

        public char getSymbol() {
            return symbol;
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }

        static Operator fromSymbol(char symbol, int position, List<Token> previousTokens) throws IllegalArgumentException {
            for (Operator operator : Operator.values()) {
                if (operator.getSymbol() == symbol) {
                    return operator;
                }
            }
            if (symbol == '-') {
                Token previousToken = !previousTokens.isEmpty() ? previousTokens.get(previousTokens.size() - 1) : null;
                if (isUnaryMinus(previousToken, symbol)) {
                    return MINUS;
                }
            }
            throw new IllegalArgumentException("Unexpected character at position " + position);
        }
    }
}