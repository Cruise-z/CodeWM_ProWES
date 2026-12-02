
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
        evaluate("3/(3-3)");  // This will throw an exception but won't halt the main method
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char c = input.charAt(position);

            if (Character.isWhitespace(c)) {
                // Skip whitespace
            } else if (Character.isDigit(c) || (c == '.') && numberBuffer.length() > 0 &&
                    numberBuffer.charAt(0) != '-') {
                // Read number characters, including decimal point
                numberBuffer.append(c);
            } else {
                // Finish number processing if we encounter an operator or parenthesis
                finishNumberToken(numberBuffer, tokens, position);

                // Operator or parenthesis tokens
                switch (c) {
                    case '+':
                        tokens.add(createOperatorToken(Operator.PLUS, position));
                        break;
                    case '-':
                        boolean unary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c);
                        tokens.add(createOperatorToken(unary ? Operator.UNARY_MINUS : Operator.MINUS, position));
                        break;
                    case '*':
                        tokens.add(createOperatorToken(Operator.MULTIPLY, position));
                        break;
                    case '/':
                        tokens.add(createOperatorToken(Operator.DIVIDE, position));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, position));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, position));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position: " + position);
                }
            }
            position++;
        }

        // Finish any remaining number processing
        finishNumberToken(numberBuffer, tokens, position);

        return tokens;
    }

    private static void finishNumberToken(StringBuilder numberBuffer, List<Token> tokens, int position) throws IllegalArgumentException {
        if (numberBuffer.length() > 0) {
            try {
                BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, numberValue, null, position - numberBuffer.length()));
                numberBuffer.setLength(0); // clear buffer
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position: " + (position - numberBuffer.length()), e);
            }
        }
    }

    private static Token createOperatorToken(Operator op, int pos) {
        return new Token(TokenType.OPERATOR, null, op, pos);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Operator> operators = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token t : tokens) {
            switch (t.type) {
                case NUMBER:
                    output.add(t);
                    break;
                case OPERATOR:
                    // Operator precedence handling
                    while (!operators.isEmpty() &&
                            isLowerPrecedenceThanLastOnStack(t.op, operators.peek())) {
                        output.add(createOperatorToken(operators.pop(), -1));
                    }
                    operators.push(t.op);
                    break;
                case LPAREN:
                    operators.push(null); // Use null as placeholder for (
                    break;
                case RPAREN:
                    // Pop operators between '(' and ')'
                    try {
                        while (true) {
                            Operator last = operators.pop();
                            if (last == null) {
                                break;
                            }
                            output.add(createOperatorToken(last, -1));
                        }
                    } catch (EmptyStackException e) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' found before matching '('");
                    }
                    break;
            }
        }

        // Pop remaining operators, which should only be +
        while (!operators.isEmpty()) {
            Operator last = operators.pop();
            if (last == null) {
                // leftover open-parenthesis handler for mismatch check
                throw new IllegalArgumentException("Mismatched parentheses: '(' has no matching ')'");
            }
            output.add(createOperatorToken(last, -1));
        }

        return output;
    }

    private static boolean isLowerPrecedenceThanLastOnStack(Operator t1, Operator t2) {
        return (t2.precedence > t1.precedence)
               || (t2.precedence == t1.precedence && t1.leftAssociative);
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token t : rpn) {
            switch (t.type) {
                case NUMBER:
                    stack.push(t.value);
                    break;
                case OPERATOR:
                    // Operator handling
                    BigDecimal rightOperand = stack.pop();
                    BigDecimal leftOperand = t.op != Operator.UNARY_MINUS ? stack.pop() : BigDecimal.ZERO;
                    stack.push(switch (t.op) {
                        case PLUS -> leftOperand.add(rightOperand);
                        case MINUS -> leftOperand.subtract(rightOperand);
                        case MULTIPLY -> leftOperand.multiply(rightOperand);
                        case DIVIDE -> divide(leftOperand, rightOperand);
                        case UNARY_MINUS -> rightOperand.negate();
                    });
                    break;
            }
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero.");
        }
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType t, BigDecimal v, Operator o, int p) {
            type = t;
            value = v;
            op = o;
            pos = p;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true),
        UNARY_MINUS('-', 4, false);  // Operator to support unary '-' as high-precedence as possible 

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char s, int p, boolean lassoc) {
            symbol = s;
            precedence = p;
            leftAssociative = lassoc;
        }
    }
}