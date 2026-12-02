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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("7-3/2");
        } catch (IllegalArgumentException e) {
            // Handle exception if needed
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        
        for (int pos = 0; pos < input.length(); pos++) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                sb.append(ch);
            } else {
                if (sb.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, pos));
                    sb.setLength(0);
                }

                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (pos == 0 || isUnaryMinus(tokens.get(tokens.size() - 1), input.charAt(pos - 1))) {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos, true));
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
                        throw new IllegalArgumentException("Illegal character '" + ch + "' at position " + pos);
                }
            }
        }

        if (sb.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, input.length() - 1));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN && 
               (currentChar == '+' || currentChar == '-') && prev.type != TokenType.LPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                           comparePrecedence(stack.peek().op, token.op) >= 0) {
                        output.add(stack.pop());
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
                            throw new IllegalArgumentException("Mismatched parentheses in expression at position " + token.pos);
                        }
                    }
                    stack.pop(); // Remove left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }

        while (!stack.isEmpty()) {
            Token t = stack.pop();
            if (t.type == TokenType.LPAREN || t.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses in expression at position " + t.pos);
            }
            output.add(t);
        }

        return output;
    }

    private static int comparePrecedence(Operator op1, Operator op2) {
        if (op1.precedence == op2.precedence) {
            return op1.leftAssociative == true ? 0 : -1;
        }
        return Integer.compare(op1.precedence, op2.precedence);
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
                        throw new IllegalArgumentException("Invalid expression: insufficient arguments for operator " + token.op.symbol);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(applyOperator(a, b, token.op, token.pos));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many operands");
        }

        return stack.pop();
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
                if (b.equals(BigDecimal.ZERO)) {
                    throw new IllegalArgumentException("Attempt to divide by zero at position " + pos);
                }
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator " + op + " at position " + pos);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;
        boolean unary;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unary = false;
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos, boolean unary) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unary = unary;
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

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}