import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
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
        // Example demo expressions
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-(-1)");
        evaluate("3/(3-3)"); // This will throw an exception and not be added to history
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        char[] chars = input.toCharArray();
        TokenType lastType = null;

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];

            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
                lastType = TokenType.NUMBER;
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i - numberBuffer.length()));
                    numberBuffer.setLength(0);
                }

                if (Operator.hasSymbol(c)) {
                    Operator op = Operator.fromSymbol(c);
                    lastType = TokenType.OPERATOR;
                    // Handle unary minus
                    if (op == Operator.MINUS && isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c, i, chars)) {
                        tokens.add(new Token(TokenType.UNARY_MINUS, null, op, i));
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, op, i));
                    }
                } else if (c == '(') {
                    lastType = TokenType.LPAREN;
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                } else if (c == ')') {
                    lastType = TokenType.RPAREN;
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                } else if (!Character.isWhitespace(c)) {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, chars.length - numberBuffer.length()));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, int pos, char[] input) {
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            // Check for double negative at the start or after another operator
            if (input.length > pos + 1 && input[pos + 1] == '-') {
                // Double negative should be converted to positive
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
                case UNARY_MINUS:
                    operatorStack.push(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.type == TokenType.OPERATOR && operatorIsLeftHigherPrecedenceThanCurrent(token.op, o2.op)) {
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
                    try {
                        while (operatorStack.peek().type != TokenType.LPAREN) {
                            outputQueue.add(operatorStack.pop());
                        }
                        operatorStack.pop(); // Remove left parenthesis
                    } catch (EmptyStackException e) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' found without matching '('");
                    }
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: '(' found without matching ')'");
            }
            outputQueue.add(o2);
        }

        return outputQueue;
    }

    private static boolean operatorIsLeftHigherPrecedenceThanCurrent(Operator o1, Operator o2) {
        return (o2.precedence > o1.precedence) || (o2.precedence == o1.precedence && o2.leftAssociative);
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case UNARY_MINUS:
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Unexpected unary '-' encountered.");
                    }
                    BigDecimal negative = stack.pop().negate();
                    stack.push(negative);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operand(s) for operator near position " + token.pos);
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
                            stack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            stack.push(divide(a, b));
                            break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown token type encountered at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Postfix expression didn't evaluated completely. Stack size " + stack.size());
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero occurred at position not specified (divide method)");
        }
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN, UNARY_MINUS
    }

    private enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static boolean hasSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return true;
                }
            }
            return false;
        }

        static Operator fromSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator symbol '" + symbol + "'");
        }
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
    }
}