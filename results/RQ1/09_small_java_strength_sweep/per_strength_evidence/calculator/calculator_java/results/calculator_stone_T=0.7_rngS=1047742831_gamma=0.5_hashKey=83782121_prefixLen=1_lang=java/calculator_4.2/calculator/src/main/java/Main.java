import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid expression: " + e.getMessage());
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("5-2/3");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);
            if (ch == ' ') {
                pos++;
                continue;
            }
            if (ch == '(' || ch == ')' || Operator.isValidSymbol(ch)) {
                if (sb.length() > 0) {
                    addNumberToken(sb, tokens, pos);
                }
                if (ch == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                } else if (ch == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                } else {
                    Operator op = Operator.fromSymbol(ch);
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                }
                pos++;
            } else if (ch == '-' && (pos == 0 || isUnaryMinus(tokens, ch))) {
                if (sb.length() > 0) {
                    addNumberToken(sb, tokens, pos);
                }
                // Consume the next digit(s) as part of this unary number
                pos = addNumberToken(sb, tokens, ++pos);
            } else if (Character.isDigit(ch) || ch == '.') {
                pos = addNumberToken(sb, tokens, ++pos);
            } else {
                throw new IllegalArgumentException("Unexpected token at position " + pos);
            }
        }
        if (sb.length() > 0) {
            addNumberToken(sb, tokens, input.length());
        }
        return tokens;
    }

    private static int addNumberToken(StringBuilder sb, List<Token> tokens, int startPos) {
        while (startPos < sb.length() && (Character.isDigit(sb.charAt(startPos)) || sb.charAt(startPos) == '.')) {
            startPos++;
        }
        String numStr = sb.toString();
        try {
            BigDecimal num = new BigDecimal(numStr);
            tokens.add(new Token(TokenType.NUMBER, num, null, startPos - numStr.length()));
            sb.setLength(0); // Reset sb for the next potential number
            return startPos;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number at position " + (startPos - numStr.length()));
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                        Token top = stack.peek();
                        if (isHigherOrEqualPrecedence(top, token)) {
                            output.add(stack.pop());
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
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        output.add(stack.pop());
                        if (stack.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                    }
                    stack.pop(); // Pop '('
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }
        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }
        return output;
    }

    private static boolean isHigherOrEqualPrecedence(Token top, Token current) {
        return top.op.precedence >= current.op.precedence;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op) {
                        case PLUS:
                            stack.push(a.add(b));
                            break;
                        case MINUS:
                            stack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            stack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            stack.push(divide(a, b));
                            break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (tokens.isEmpty()) {
            return true;
        }
        Token last = tokens.get(tokens.size() - 1);
        return (last.type == TokenType.OPERATOR && last.op != Operator.MULTIPLY && last.op != Operator.DIVIDE)
                || last.type == TokenType.LPAREN;
    }

    private static class Token {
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

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 1, true), MINUS('-', 1, true), MULTIPLY('*', 2, true), DIVIDE('/', 2, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public static Operator fromSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }

        public static boolean isValidSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return true;
                }
            }
            return false;
        }
    }
}