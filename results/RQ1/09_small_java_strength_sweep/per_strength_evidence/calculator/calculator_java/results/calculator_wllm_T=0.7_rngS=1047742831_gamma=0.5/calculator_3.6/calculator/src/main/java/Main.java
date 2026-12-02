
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
        // Deterministic demo evaluating fixed expressions
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numBuilder = new StringBuilder();
        for (int pos = 0; pos < input.length(); pos++) {
            char ch = input.charAt(pos);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (ch >= '0' && ch <= '9' || ch == '.') {
                numBuilder.append(ch);
            } else {
                if (numBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), Operator.PLUS, numBuilder.length() + pos));
                    numBuilder.setLength(0);
                }
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch, pos, input)) {
                    tokens.add(new Token(TokenType.OPERATOR, "0", Operator.MINUS, pos));
                } else if (Operator.isOperatorSymbol(ch)) {
                    tokens.add(new Token(TokenType.OPERATOR, String.valueOf(ch), Operator.bySymbol(ch), pos));
                } else if (ch == '(') {
                    tokens.add(new Token(TokenType.LPAREN, String.valueOf(ch), Operator.PLUS, pos));
                } else if (ch == ')') {
                    tokens.add(new Token(TokenType.RPAREN, String.valueOf(ch), Operator.PLUS, pos));
                } else {
                    throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                }
            }
        }
        if (numBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), Operator.PLUS, numBuilder.length() + input.length()));
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char current, int pos, String input) {
        if (current != '-') {
            return false;
        }
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            if (input.length() == pos + 1 || !isValidNumberStart(input.charAt(pos + 1))) {
                throw new IllegalArgumentException("Invalid character '-' at position " + pos + ", expected '-' to be unary but found non-numeric or missing operand after.");
            }
            return true;
        }
        return false;
    }

    private static boolean isValidNumberStart(char next) {
        return Character.isDigit(next) || next == '.';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER -> rpn.add(token);
                case OPERATOR -> {
                    while (!operators.empty() && precedenceComparison(operators.peek(), token) >= 0) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                }
                case LPAREN -> operators.push(token);
                case RPAREN -> {
                    boolean hasLeftParen = false;
                    while (!operators.empty()) {
                        Token poppedToken = operators.pop();
                        if (poppedToken.type.equals(TokenType.LPAREN)) {
                            hasLeftParen = true;
                            break;
                        } else {
                            rpn.add(poppedToken);
                        }
                    }
                    if (!hasLeftParen) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' without matching '('");
                    }
                }
            }
        }
        while (!operators.empty()) {
            Token poppedToken = operators.pop();
            if (poppedToken.type.equals(TokenType.LPAREN) || poppedToken.type.equals(TokenType.RPAREN)) {
                throw new IllegalArgumentException("Mismatched parentheses: '(' without matching ')'");
            }
            rpn.add(poppedToken);
        }
        return rpn;
    }

    private static int precedenceComparison(Token left, Token right) {
        if (left.type != TokenType.OPERATOR || right.type != TokenType.OPERATOR) {
            return Integer.MIN_VALUE;
        }
        return Integer.compare(left.op.precedence, right.op.precedence)
                * (left.op.leftAssociative ? 1 : -1);
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();
        for (Token token : rpn) {
            if (token.type.equals(TokenType.NUMBER)) {
                operands.push(token.value);
            } else if (token.type.equals(TokenType.OPERATOR)) {
                if (operands.size() < 2) {
                    throw new IllegalArgumentException("Unexpected token " + token + ", expected two operands");
                }
                BigDecimal b = operands.pop();
                BigDecimal a = operands.pop();
                operands.push(switch (token.op.symbol) {
                    case '+' -> a.add(b);
                    case '-' -> a.subtract(b);
                    case '*' -> a.multiply(b);
                    case '/' -> divide(a, b);
                    default -> throw new IllegalArgumentException("Unknown operator " + token);
                });
            }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException("Unexpected RPN expression, expected one result but found multiple operands");
        }
        return operands.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, String str, Operator op, int pos) {
            this.pos = pos;
            if (type.equals(TokenType.NUMBER)) {
                try {
                    value = new BigDecimal(str);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number literal at position " + pos + ", value: " + str);
                }
            }
            if (type.equals(TokenType.OPERATOR)) {
                this.op = op;
            }
            if (type.equals(TokenType.LPAREN) || type.equals(TokenType.RPAREN)) {
                // Parentheses don't have associated values or operations
            }
            this.type = type;
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN;

        @Override
        public String toString() {
            return name();
        }
    }

    enum Operator {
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

        static boolean isOperatorSymbol(char c) {
            for (Operator o : Operator.values()) {
                if (o.symbol == c) {
                    return true;
                }
            }
            return false;
        }

        static Operator bySymbol(char c) {
            for (Operator o : Operator.values()) {
                if (o.symbol == c) {
                    return o;
                }
            }
            throw new IllegalArgumentException("Unknown operator symbol '" + c + "'");
        }
    }
}