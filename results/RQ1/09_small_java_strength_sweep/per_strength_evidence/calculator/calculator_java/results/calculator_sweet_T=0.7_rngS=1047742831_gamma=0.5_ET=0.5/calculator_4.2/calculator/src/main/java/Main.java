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
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i - numberBuffer.length()));
                    numberBuffer.setLength(0);
                }
                Operator op = Operator.fromSymbol(c);
                if (op != null) {
                    tokens.add(new Token(TokenType.OPERATOR, null, op, i));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                } else {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - numberBuffer.length()));
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR) {
                        Token o2 = operatorStack.peek();
                        if (o2.op.precedence >= token.op.precedence &&
                                (o2.op.precedence > token.op.precedence || o2.op.leftAssociative)) {
                            outputQueue.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: no matching left parenthesis for right parenthesis at position " + token.pos);
                    }
                    operatorStack.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type.name() + " at position " + token.pos);
            }
        }
        while (!operatorStack.isEmpty()) {
            Token remaining = operatorStack.pop();
            if (remaining.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: no matching right parenthesis for left parenthesis at position " + remaining.pos);
            }
            outputQueue.add(remaining);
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
                    throw new IllegalArgumentException("Insufficient operands for operator " + token.op.symbol + " at position " + token.pos);
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                try {
                    stack.push(token.op.apply(a, b));
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException("Division by zero at position " + token.pos);
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Expression resulted in invalid RPN output");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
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
        PLUS('+', 2, true, (a, b) -> a.add(b)),
        MINUS('-', 2, true, (a, b) -> a.subtract(b)),
        MULTIPLY('*', 3, true, (a, b) -> a.multiply(b)),
        DIVIDE('/', 3, true, Main::divide);

        char symbol;
        int precedence;
        boolean leftAssociative;
        BinaryOperation operation;

        Operator(char symbol, int precedence, boolean leftAssociative, BinaryOperation operation) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
            this.operation = operation;
        }

        static Operator fromSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            return null;
        }

        BigDecimal apply(BigDecimal a, BigDecimal b) {
            return operation.apply(a, b);
        }

        interface BinaryOperation {
            BigDecimal apply(BigDecimal a, BigDecimal b);
        }
    }
}