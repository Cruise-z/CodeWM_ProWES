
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
            } else if (Operator.isValid(ch)) {
                if (numBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), 0));
                    numBuilder.setLength(0);
                }
                tokens.add(new Token(TokenType.OPERATOR, ch, pos));
            } else if (ch == '(') {
                if (numBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), 0));
                    numBuilder.setLength(0);
                }
                tokens.add(new Token(TokenType.LPAREN, ch, pos));
            } else if (ch == ')') {
                if (numBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), 0));
                    numBuilder.setLength(0);
                }
                tokens.add(new Token(TokenType.RPAREN, ch, pos));
            } else {
                throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
            }
        }
        if (numBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, numBuilder.toString(), 0));
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER -> output.add(token);
                case OPERATOR -> {
                    Operator currentOp = Operator.valueOf(token.op.symbol);
                    while (!operators.isEmpty()) {
                        Token peeked = operators.peek();
                        if (peeked.type != TokenType.OPERATOR) break;
                        Operator topOp = Operator.valueOf(peeked.op.symbol);
                        boolean isLeftAssocAndLowerOrEqualPrec = topOp.leftAssociative &&
                                topOp.precedence >= currentOp.precedence;
                        boolean isNotLeftAssocAndHigherPrec = !topOp.leftAssociative &&
                                topOp.precedence > currentOp.precedence;
                        if (isLeftAssocAndLowerOrEqualPrec || isNotLeftAssocAndHigherPrec) {
                            output.add(operators.pop());
                        } else {
                            break;
                        }
                    }
                    operators.push(token);
                }
                case LPAREN -> operators.push(token);
                case RPAREN -> {
                    boolean mismatchFound = false;
                    while (!operators.empty() && operators.peek().type != TokenType.LPAREN) {
                        mismatchFound = operators.isEmpty();
                        output.add(operators.pop());
                    }
                    if (operators.empty() || mismatchFound) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                    }
                    operators.pop();
                }
            }
        }
        while (!operators.empty()) {
            Token poppedToken = operators.pop();
            if (poppedToken.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses found");
            }
            output.add(poppedToken);
        }
        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER -> operands.push(token.value);
                case OPERATOR -> {
                    if (operands.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands at operator '" +
                                token.op.symbol + "'");
                    }
                    BigDecimal right = operands.pop();
                    BigDecimal left = operands.pop();
                    operands.push(switch (token.op.symbol) {
                        case '+' -> left.add(right);
                        case '-' -> left.subtract(right);
                        case '*' -> left.multiply(right);
                        case '/' -> divide(left, right);
                        default -> throw new IllegalArgumentException("Unknown operator '" +
                                token.op.symbol + "'");
                    });
                }
                default -> throw new IllegalArgumentException("Unexpected token " + token);
            }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException("Invalid expression, too many operands");
        }
        return operands.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || (prev.type != TokenType.NUMBER && currentChar == '-' &&
                (prev.type != TokenType.RPAREN || isUnaryAfterRParen(prev, rpn.subList(0, rpn.indexOf(currentToken))));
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

        Token(TokenType type, String number, int pos) {
            this.type = type;
            this.value = new BigDecimal(number);
            this.pos = pos;
            this.op = null;
        }

        Token(TokenType type, char symbol, int pos) {
            this.type = type;
            this.value = null;
            this.pos = pos;
            this.op = Operator.valueOf(symbol);
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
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

        static Operator valueOf(char symbol) {
            for (Operator o : Operator.values()) {
                if (o.symbol == symbol) {
                    return o;
                }
            }
            throw new IllegalArgumentException("Unknown operator '" + symbol + "'");
        }

        static boolean isValid(char symbol) {
            for (Operator o : Operator.values()) {
                if (o.symbol == symbol) {
                    return true;
                }
            }
            return false;
        }
    }
}