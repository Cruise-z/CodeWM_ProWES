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
    private static final int DIVISION_SCALE = 10;
    private static final MathContext MC = new MathContext(DIVISION_SCALE, RoundingMode.HALF_UP);

    public static BigDecimal evaluate(final String expr) throws IllegalArgumentException {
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

    public static void main(final String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("2/0"); // This will throw an exception
        } catch (IllegalArgumentException e) {
            // Expected error for division by zero
        }
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (c == '.' || Character.isDigit(c)) {
                number.append(c);
            } else {
                addNumberToTokens(number, tokens, i);
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                        break;
                    case '-':
                        if (isUnaryMinus(prevToken(tokens), c)) {
                            number.append('-'); // Handle unary minus by appending to number
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, i));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, i));
                        break;
                    default:
                        throw invalidChar(c, i);
                }
            }
        }
        addNumberToTokens(number, tokens, input.length());
        return tokens;
    }

    private static Token prevToken(final List<Token> tokens) {
        return tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
    }

    private static void addNumberToTokens(final StringBuilder number, final List<Token> tokens, final int pos) {
        if (number.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, pos));
            } catch (NumberFormatException e) {
                throw invalidNumber(e.getMessage(), pos);
            }
            number.setLength(0); // Clear the buffer for reuse
        }
    }

    private static List<Token> toRPN(final List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && precedenceRuleApplies(operators.peek(), token)) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && !operators.peek().type.equals(TokenType.LPAREN)) {
                        rpn.add(operators.pop());
                    }
                    if (operators.isEmpty() || !operators.pop().type.equals(TokenType.LPAREN)) {
                        throw unmatchedParentheses(token.pos);
                    }
                    break;
                default:
                    throw unknownToken(token.pos);
            }
        }
        while (!operators.isEmpty()) {
            Token op = operators.pop();
            if (op.type.equals(TokenType.LPAREN) || op.type.equals(TokenType.RPAREN)) {
                throw unmatchedParentheses(op.pos);
            }
            rpn.add(op);
        }
        return rpn;
    }

    private static boolean precedenceRuleApplies(final Token op1, final Token op2) {
        return op1.type.equals(TokenType.OPERATOR) && op2.type.equals(TokenType.OPERATOR) &&
                ((op1.op.precedence > op2.op.precedence) || 
                (op1.op.precedence == op2.op.precedence && op2.op.leftAssociative));
    }

    private static BigDecimal evalRPN(final List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw insufficientOperands(token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op.symbol) {
                        case '+':
                            stack.push(a.add(b, MC));
                            break;
                        case '-':
                            stack.push(a.subtract(b, MC));
                            break;
                        case '*':
                            stack.push(a.multiply(b, MC));
                            break;
                        case '/':
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw divideByZero(token.pos);
                            }
                            stack.push(a.divide(b, MC));
                            break;
                        default:
                            throw unknownOperator(token.pos, token.op.symbol);
                    }
                    break;
                default:
                    throw unknownToken(token.pos);
            }
        }
        if (stack.size() != 1) {
            throw malformedExpression();
        }
        return stack.pop().stripTrailingZeros();
    }

    private static IllegalArgumentException unknownToken(final int position) {
        return new IllegalArgumentException("Unknown token at position " + position);
    }

    private static IllegalArgumentException unknownOperator(final int position, final char symbol) {
        return new IllegalArgumentException("Unknown operator '" + symbol + "' at position " + position);
    }

    private static IllegalArgumentException insufficientOperands(final int position) {
        return new IllegalArgumentException("Insufficient operands for operator at position " + position);
    }

    private static IllegalArgumentException divideByZero(final int position) {
        return new IllegalArgumentException("Division by zero at position " + position);
    }

    private static IllegalArgumentException unmatchedParentheses(final int position) {
        return new IllegalArgumentException("Unmatched parenthesis at position " + position);
    }

    private static IllegalArgumentException invalidChar(final char character, final int position) {
        return new IllegalArgumentException("Invalid character '" + character + "' at position " + position);
    }

    private static IllegalArgumentException invalidNumber(final String reason, final int position) {
        return new IllegalArgumentException("Invalid number at position " + position + ": " + reason);
    }

    private static IllegalArgumentException malformedExpression() {
        return new IllegalArgumentException("Malformed expression");
    }

    private static boolean isUnaryMinus(final Token previousToken, final char currentChar) {
        return previousToken == null ||
               previousToken.type.equals(TokenType.OPERATOR) ||
               previousToken.type.equals(TokenType.LPAREN);
    }

    private static class Token {
        Token(final TokenType type, final BigDecimal value, final Operator op, final int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true), MINUS('-', 2, true), MULTIPLY('*', 3, true), DIVIDE('/', 3, true);
        
        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        @Override
        public String toString() {
            return Character.toString(symbol);
        }
    }
}