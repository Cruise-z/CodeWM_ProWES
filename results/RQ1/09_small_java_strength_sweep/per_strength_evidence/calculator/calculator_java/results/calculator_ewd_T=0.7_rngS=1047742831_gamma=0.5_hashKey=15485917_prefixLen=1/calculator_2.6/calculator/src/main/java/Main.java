import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);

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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.out.println("Error during demo: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        Token prevToken = null;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                        tokens.add(new Token(TokenType.NUMBER, numberValue, null, i));
                        numberBuffer.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + i);
                    }
                }
                switch (c) {
                    case '+':
                    case '-':
                        Token opToken;
                        if (isUnaryMinus(prevToken, c, tokens)) {
                            opToken = new Token(TokenType.OPERATOR, null, Operator.MINUS, i);
                        } else {
                            opToken = new Token(TokenType.OPERATOR, null, Operator.forSymbol(c), i);
                        }
                        tokens.add(opToken);
                        prevToken = opToken;
                        break;
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.forSymbol(c), i));
                        prevToken = tokens.get(tokens.size() - 1);
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, i));
                        prevToken = tokens.get(tokens.size() - 1);
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, i));
                        prevToken = tokens.get(tokens.size() - 1);
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuffer.length() > 0) {
            try {
                BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, numberValue, null, numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at end of expression");
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, List<Token> tokens) {
        if (currentChar != '-') {
            return false;
        }
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            if (!tokens.isEmpty() && tokens.get(tokens.size() - 1).type == TokenType.OPERATOR) {
                return false;
            }
            return true;
        }
        return false;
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
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.type != TokenType.OPERATOR) {
                            break;
                        }
                        if (!token.op.isLeftAssociative && token.precedence() <= o2.op.precedence() ||
                                token.op.isLeftAssociative && token.precedence() < o2.op.precedence()) {
                            operatorStack.pop();
                            outputQueue.add(o2);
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
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop(); // Discard '('
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type);
            }
        }
        while (!operatorStack.isEmpty()) {
            Token t = operatorStack.pop();
            if (t.type == TokenType.LPAREN || t.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(t);
        }
        return outputQueue;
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
                        throw new IllegalArgumentException("Missing operand for " + token.op.symbol);
                    }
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
                            stack.push(a.multiply(b, MC));
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            stack.push(divide(a, b));
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown operation " + token.op.symbol);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    private static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        int precedence() {
            if (type == TokenType.OPERATOR && op != null) {
                return op.precedence;
            }
            throw new IllegalStateException("Token is not an operator");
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

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator forSymbol(char symbol) {
            for (Operator o : Operator.values()) {
                if (o.symbol == symbol) {
                    return o;
                }
            }
            throw new IllegalArgumentException("Unknown operator " + symbol);
        }
    }
}