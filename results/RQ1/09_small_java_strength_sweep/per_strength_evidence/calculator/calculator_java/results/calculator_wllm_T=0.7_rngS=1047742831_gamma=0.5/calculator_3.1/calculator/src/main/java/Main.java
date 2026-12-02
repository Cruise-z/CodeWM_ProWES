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
        StringBuilder numberBuffer = new StringBuilder();
        for (int pos = 0; pos < input.length(); pos++) {
            char ch = input.charAt(pos);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (Character.isDigit(ch) || ch == '.') {
                numberBuffer.append(ch);
                continue;
            }
            if (numberBuffer.length() > 0) {
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos - numberBuffer.length()));
                    numberBuffer.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number at position " + (pos - numberBuffer.length()) + ": " + numberBuffer.toString(), e);
                }
            }
            switch (ch) {
                case '+':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                    break;
                case '-':
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch, pos, input)) {
                        numberBuffer.append(ch);
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                    }
                    break;
                case '*':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, pos));
                    break;
                case '/':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, pos));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected character at position " + pos + ": " + ch);
            }
        }
        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (input.length() - numberBuffer.length()) + ": " + numberBuffer.toString(), e);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, int pos, String input) {
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            if (pos + 1 < input.length()) {
                char nextChar = input.charAt(pos + 1);
                return Character.isDigit(nextChar) || nextChar == '.';
            }
        }
        return false;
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
                    while (!operators.isEmpty() && precedenceOf(operators.peek().op) >= precedenceOf(token.op) &&
                            (associativityOf(operators.peek().op) || precedenceOf(operators.peek().op) > precedenceOf(token.op))) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.peek().type != TokenType.LPAREN) {
                        rpn.add(operators.pop());
                    }
                    if (operators.isEmpty() || operators.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }
        while (!operators.isEmpty()) {
            Token op = operators.pop();
            if (op.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            rpn.add(op);
        }
        return rpn;
    }

    private static int precedenceOf(Operator op) {
        return op.precedence;
    }

    private static boolean associativityOf(Operator op) {
        return op.leftAssociative;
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
                        throw new IllegalArgumentException("Not enough operands for operator " + token.op.symbol + " at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    });
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: leftover values on stack");
        }
        return stack.pop();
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

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
    }
}