import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final Map<Operator, Integer> PRECEDENCE = new EnumMap<>(Operator.class);

    static {
        PRECEDENCE.put(Operator.PLUS, 1);
        PRECEDENCE.put(Operator.MINUS, 1);
        PRECEDENCE.put(Operator.MULTIPLY, 2);
        PRECEDENCE.put(Operator.DIVIDE, 2);
    }

    public static void main(String[] args) {
        try {
            // Deterministic demo evaluations
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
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
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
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
            } else if (currentChar == '+' || currentChar == '-' || currentChar == '*' || currentChar == '/') {
                Operator op = Operator.fromSymbol(currentChar);
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar)) {
                    tokens.add(new Token(TokenType.OP, null, op, pos, true));
                } else {
                    tokens.add(new Token(TokenType.OP, null, op, pos));
                }
                pos++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character at position " + pos + ": " + currentChar);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OP) && currentChar == '-';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() && isOperator(operatorStack.peek().op)
                            && ((operatorStack.peek().op.leftAssociative && PRECEDENCE.get(operatorStack.peek().op) <= PRECEDENCE.get(token.op))
                                    || PRECEDENCE.get(operatorStack.peek().op) < PRECEDENCE.get(token.op))) {
                        outputQueue.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && isOperator(operatorStack.peek().op)) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token at position " + token.pos);
            }
        }

        while (!operatorStack.isEmpty()) {
            if (isOperator(operatorStack.peek().op) || operatorStack.peek().type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses or operator left in stack");
            }
            outputQueue.add(operatorStack.pop());
        }

        return outputQueue;
    }

    private static boolean isOperator(Operator op) {
        return op != null;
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
                        throw new IllegalArgumentException("Invalid RPN: insufficient operands for operation at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(applyOperator(a, b, token.op));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid RPN: unexpected token at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN: multiple operands remain in stack after evaluation");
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
                throw new IllegalArgumentException("Unsupported operator: " + op);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;
        boolean unaryMinus;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this(type, value, op, pos, false);
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos, boolean unaryMinus) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unaryMinus = unaryMinus;
        }
    }

    private enum TokenType {
        NUMBER, OP, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator fromSymbol(char symbol) {
            for (Operator operator : values()) {
                if (operator.symbol == symbol) {
                    return operator;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }
    }
}