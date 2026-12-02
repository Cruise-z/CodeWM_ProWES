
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
        // Perform a deterministic demo to ensure the calculator works as expected
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("5-3/2");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isWhitespace(c)) {
                continue;
            } else if (isDigit(c) || c == '.') {
                numBuilder.append(c);
                if (i + 1 == input.length() || !isDigit(input.charAt(i + 1)) && input.charAt(i + 1) != '.') {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, i));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + numBuilder.toString(), e);
                    }
                    numBuilder.setLength(0);
                }
            } else if (isOperator(c) || c == '(' || c == ')') {
                if (!numBuilder.isEmpty()) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, i));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + numBuilder.toString(), e);
                    }
                    numBuilder.setLength(0);
                }

                if (c == '-' && (tokens.isEmpty() || isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c))) {
                    if (i + 1 == input.length() || !isDigit(input.charAt(i + 1)) && input.charAt(i + 1) != '.') {
                        throw new IllegalArgumentException("Unexpected '-' at position " + i);
                    }
                    int j = i + 1;
                    while (j < input.length() && (isDigit(input.charAt(j)) || input.charAt(j) == '.')) {
                        numBuilder.append(input.charAt(j));
                        j++;
                    }
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal("-" + numBuilder.toString()), null, i));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: -" + numBuilder.toString(), e);
                    }
                    i = j - 1; // Move the index to the end of the negative number
                    numBuilder.setLength(0);
                } else if (isOperator(c)) {
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.valueOf(Character.toString(c)), i));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                }
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    Operator currentOp = token.op;
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR) {
                        Token peekOperator = operators.peek().op;
                        boolean isHigherPrecedence = peekOperator.precedence > currentOp.precedence;
                        boolean isSamePrecedenceAndRightAssociative = peekOperator.precedence == currentOp.precedence && currentOp.leftAssociative;
                        if (isHigherPrecedence || isSamePrecedenceAndRightAssociative) {
                            rpn.add(operators.pop());
                        } else {
                            break;
                        }
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    boolean foundMatchingParenthesis = false;
                    while (!operators.isEmpty()) {
                        Token poppedToken = operators.pop();
                        if (poppedToken.type == TokenType.LPAREN) {
                            foundMatchingParenthesis = true;
                            break;
                        } else if (poppedToken.type != TokenType.OPERATOR) {
                            throw new IllegalArgumentException("Unexpected token " + poppedToken.value + ", " + poppedToken.op + ", " + poppedToken.pos + ")");
                        } else {
                            rpn.add(poppedToken);
                        }
                    }
                    if (!foundMatchingParenthesis) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token " + token.value + ", " + token.op + ", " + token.pos + ")");
            }
        }
        while (!operators.isEmpty()) {
            Token poppedToken = operators.pop();
            if (poppedToken.type == TokenType.OPERATOR) {
                rpn.add(poppedToken);
            } else if (poppedToken.type == TokenType.LPAREN || poppedToken.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
        }
        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operands.push(token.value);
                    break;
                case OPERATOR:
                    if (operands.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands for operator " + token.op.symbol + " at position " + token.pos);
                    }
                    BigDecimal b = operands.pop();
                    BigDecimal a = operands.pop();
                    operands.push(switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    });
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token " + token.value + ", " + token.op + ", " + token.pos + ")");
            }
        }
        if (operands.size() != 1) {
            throw new IllegalArgumentException("Invalid arithmetic expression: leftover operand(s)");
        }
        return operands.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN && currentChar == '-';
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

        static Operator valueOf(String symbol) {
            return switch (symbol) {
                case "+" -> PLUS;
                case "-" -> MINUS;
                case "*" -> MULTIPLY;
                case "/" -> DIVIDE;
                default -> throw new IllegalArgumentException("Unknown operator '" + symbol + "'");
            };
        }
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