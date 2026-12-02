import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final MathContext DIVISION_MATH_CONTEXT = new MathContext(10, RoundingMode.HALF_UP);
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
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5/2");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                sb.append(ch);
            } else {
                if (sb.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, pos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + (pos - sb.length()));
                    }
                    sb.setLength(0);
                }

                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).type == TokenType.OPERATOR ||
                            tokens.get(tokens.size() - 1).type == TokenType.LPAREN) {
                            tokens.add(tokenize(input, Token.UNARY_OPERATOR, tokens, Token.MINUS, pos, false));
                        } else {
                            tokens.add(tokenize(input, Token.BINARY_OPERATOR, tokens, Token.MINUS, pos, true));
                        }
                        break;
                    case '*':
                        tokens.add(tokenize(input, Token.BINARY_OPERATOR, tokens, Token.MULTIPLY, pos, true));
                        break;
                    case '/':
                        tokens.add(tokenize(input, Token.BINARY_OPERATOR, tokens, Token.DIVIDE, pos, true));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position " + pos);
                }
            }
            pos++;
        }

        if (sb.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, input.length() - sb.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at the end of expression");
            }
        }

        return tokens;
    }

    private static Token tokenize(String input, TokenType type, List<Token> tokens, Token operator, int pos, boolean isBinary) {
        if (!isBinary && tokens.isEmpty()) {
            throw new IllegalArgumentException(operator.symbol + ": expected operand at the begin of expression");
        } else if (!isBinary && tokens.get(tokens.size() - 1).type != TokenType.NUMBER &&
                   !isUnaryMinus(tokens.get(tokens.size() - 1), input.charAt(pos))) {
            throw new IllegalArgumentException(operator.symbol + ": expected operand at " + (pos - 1));
        } else if (tokens.isEmpty() || tokens.get(tokens.size() - 1).type != TokenType.NUMBER) {
            throw new IllegalArgumentException(operator.symbol + ": expected operand at " + (pos - 1));
        }
        return new Token(type, null, operator.op, pos);
    }

    private static boolean isUnaryMinus(Token prev, char ch) {
        return prev == null || (prev.type != TokenType.NUMBER && !(prev.type == TokenType.LPAREN && ch == '-'));
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR &&
                           ((operatorStack.peek().op.precedence > token.op.precedence) ||
                            (operatorStack.peek().op.precedence == token.op.precedence && operatorStack.peek().op.leftAssociative))) {
                        output.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        output.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at " + (tokens.indexOf(token)));
                    }
                    operatorStack.pop(); // discard left parenthesis
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at " + (tokens.indexOf(operatorStack.peek())));
            }
            output.add(operatorStack.pop());
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    valueStack.push(token.value);
                    break;
                case OPERATOR:
                    if (valueStack.size() < 2) {
                        throw new IllegalArgumentException("Unexpected operator " + token.op.symbol + " at " + (rpn.indexOf(token)));
                    }
                    BigDecimal b = valueStack.pop();
                    BigDecimal a = valueStack.pop();
                    switch (token.op) {
                        case PLUS:
                            valueStack.push(a.add(b));
                            break;
                        case MINUS:
                            valueStack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            valueStack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Cannot divide by zero at " + (rpn.indexOf(token)));
                            }
                            valueStack.push(divide(a, b));
                            break;
                        default:
                            throw new IllegalStateException("Unexpected operator " + token.op.symbol + " at " + (rpn.indexOf(token)));
                    }
                    break;
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalStateException("Unexpected end of expression");
        }

        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal dividend, BigDecimal divisor) {
        return dividend.divide(divisor, DIVISION_MATH_CONTEXT);
    }

    static class Token {
        static final String UNARY_OPERATOR = "UNARY_OPERATOR";
        static final String BINARY_OPERATOR = "BINARY_OPERATOR";

        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true), MINUS('-', 2, true), MULTIPLY('*', 3, true), DIVIDE('/', 3, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}