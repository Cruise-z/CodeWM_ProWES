
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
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

        static Operator forSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            return null;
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

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(new ArrayList<>(HISTORY));
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char c = input.charAt(pos);
            switch (c) {
                case ' ':
                    pos++;
                    break;
                case '+':
                case '-':
                case '*':
                case '/':
                    checkForBinaryMinus(tokens, c);
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.forSymbol(c), pos));
                    pos++;
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                    pos++;
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                    pos++;
                    break;
                default:
                    if (Character.isDigit(c) || c == '.') {
                        int numStart = pos;
                        while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                            pos++;
                        }
                        String numStr = input.substring(numStart, pos);
                        try {
                            BigDecimal value = new BigDecimal(numStr);
                            tokens.add(new Token(TokenType.NUMBER, value, null, numStart));
                        } catch (NumberFormatException e) {
                            throw syntaxError("Invalid number: " + numStr, numStart);
                        }
                    } else {
                        throw syntaxError("Invalid character '" + c + "'", pos);
                    }
            }
        }
        return tokens;
    }

    private static void checkForBinaryMinus(List<Token> tokens, char c) {
        if (c == '-' && (tokens.isEmpty() || isBinaryMinus(tokens))) {
            Token numberToken = new Token(TokenType.NUMBER, BigDecimal.ZERO, null, tokens.size() - 1);
            Token minusToken = new Token(TokenType.OPERATOR, null, Operator.MINUS, numberToken.pos);
            tokens.add(numberToken);
            tokens.add(minusToken);
        }
    }

    private static boolean isBinaryMinus(List<Token> tokens) {
        Token lastToken = tokens.get(tokens.size() - 1);
        return lastToken.type != TokenType.NUMBER && lastToken.type != TokenType.RPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> operators = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty()) {
                        Token o2 = operators.peek();
                        if (o2.type != TokenType.OPERATOR) {
                            break;
                        }
                        boolean isLeftAssociative = token.op.leftAssociative && token.op.precedence <= o2.op.precedence ||
                                !token.op.leftAssociative && token.op.precedence < o2.op.precedence;
                        if (isLeftAssociative) {
                            output.add(operators.pop());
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
                    while (!operators.isEmpty()) {
                        Token o2 = operators.pop();
                        if (o2.type == TokenType.LPAREN) {
                            break;
                        }
                        output.add(o2);
                    }
                    if (operators.isEmpty()) {
                        throw syntaxError("Mismatched parentheses", token.pos);
                    }
                    break;
            }
        }

        while (!operators.isEmpty()) {
            Token o2 = operators.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw syntaxError("Mismatched parentheses", o2.pos);
            }
            output.add(o2);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    BigDecimal b = pop(stack, token);
                    BigDecimal a = pop(stack, token);
                    stack.push(applyOperator(a, b, token.op));
                    break;
            }
        }

        if (stack.isEmpty()) {
            throw syntaxError("Empty expression", -1);
        }

        BigDecimal result = pop(stack, null);
        if (!stack.isEmpty()) {
            throw syntaxError("Too many operands", -1);
        }

        return result;
    }

    private static BigDecimal pop(Stack<BigDecimal> stack, Token token) throws IllegalArgumentException {
        if (stack.isEmpty()) {
            throw syntaxError("Too few operands", token == null ? -1 : token.pos);
        }
        return stack.pop();
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) {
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
                throw syntaxError("Unknown operator", -1); // This should never happen
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw syntaxError("Division by zero", -1); // Position cannot be determined in this context, so we use -1 as a placeholder.
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    private static IllegalArgumentException syntaxError(String msg, int pos) {
        return pos == -1 ? new IllegalArgumentException(msg)
                         : new IllegalArgumentException(msg + " (at position " + pos + ")");
    }
}