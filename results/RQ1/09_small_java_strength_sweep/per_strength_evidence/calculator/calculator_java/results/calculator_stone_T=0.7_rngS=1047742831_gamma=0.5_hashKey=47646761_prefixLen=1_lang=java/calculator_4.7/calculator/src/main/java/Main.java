import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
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
            // Deterministic demo
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage()); // Avoiding IO, this should ideally be handled differently
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                String numberStr = input.substring(start, pos);
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberStr), null, start));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number: " + numberStr);
                }
            } else if (isOperatorChar(currentChar)) {
                Operator op = findOperatorBySymbol(currentChar);
                Token previousToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                boolean unaryMinus = isUnaryMinus(previousToken, currentChar);
                tokens.add(new Token(unaryMinus ? null : TokenType.OPERATOR, null, op, pos));
                pos++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character: " + currentChar + " at position " + pos);
            }
        }
        return tokens;
    }

    private static boolean isOperatorChar(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        if (prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OPERATOR) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> ops = new Stack<>();
        List<Token> output = new ArrayList<>();
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!ops.empty()) {
                        Token topOp = ops.peek();
                        if (topOp.type == TokenType.OPERATOR && ((topOp.op.precedence > token.op.precedence) ||
                            (topOp.op.precedence == token.op.precedence && token.op.leftAssociative))) {
                            output.add(ops.pop());
                        } else {
                            break;
                        }
                    }
                    ops.push(token);
                    break;
                case LPAREN:
                    ops.push(token);
                    break;
                case RPAREN:
                    while (!ops.empty()) {
                        Token topOp = ops.pop();
                        if (topOp.type == TokenType.LPAREN) {
                            break;
                        } else {
                            output.add(topOp);
                        }
                    }
                    if (ops.empty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: missing left parenthesis");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid token type: " + token.type);
            }
        }
        while (!ops.empty()) {
            Token remaining = ops.pop();
            if (remaining.type == TokenType.LPAREN || remaining.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: missing right parenthesis");
            }
            output.add(remaining);
        }
        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> values = new Stack<>();
        for (int i = 0; i < rpn.size(); i++) {
            Token token = rpn.get(i);
            switch (token.type) {
                case NUMBER:
                    values.push(token.value);
                    break;
                case OPERATOR:
                    if (values.size() < 2) {
                        throw new IllegalArgumentException("Invalid RPN: insufficient operands for operation at position " + token.pos);
                    }
                    BigDecimal b = values.pop();
                    BigDecimal a = values.pop();
                    BigDecimal result = applyOperator(a, b, token.op, token.pos);
                    values.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid RPN: token of type '" + token.type + "' found at position " + token.pos);
            }
        }
        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN: multiple operands remain in the stack after evaluation");
        }
        return values.pop();
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op, int pos) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero error at position " + pos);
                }
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + op);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    private static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        private Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        private static final Map<Character, Operator> OPERATOR_MAP = new EnumMap<>(char.class);

        static {
            for (Operator operator : Operator.values()) {
                OPERATOR_MAP.put(operator.symbol, operator);
            }
        }

        private Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        private static Operator findOperatorBySymbol(char symbol) {
            Operator operator = OPERATOR_MAP.get(symbol);
            if (operator == null) {
                throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
            }
            return operator;
        }
    }
}