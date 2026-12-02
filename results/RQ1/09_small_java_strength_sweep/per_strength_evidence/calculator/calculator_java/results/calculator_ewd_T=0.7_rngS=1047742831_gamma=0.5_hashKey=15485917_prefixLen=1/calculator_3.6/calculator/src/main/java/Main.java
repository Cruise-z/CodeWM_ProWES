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
            if (c == ' ') {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                addNumberIfPresent(number, tokens, i);
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Token opToken = new Token(TokenType.OPERATOR, null, Operator.forSymbol(c), i);
                        tokens.add(opToken);
                        break;
                    case '(':
                    case ')':
                        TokenType tokenType = c == '(' ? TokenType.LPAREN : TokenType.RPAREN;
                        Token parenToken = new Token(tokenType, null, null, i);
                        tokens.add(parenToken);
                        break;
                    default:
                        throw invalidChar(c);
                }
                number = new StringBuilder();
            }
        }
        addNumberIfPresent(number, tokens, input.length());
        return tokens;
    }

    private static void addNumberIfPresent(StringBuilder number, List<Token> tokens, int position) {
        if (number.length() > 0) {
            BigDecimal numValue;
            try {
                numValue = new BigDecimal(number.toString());
            } catch (NumberFormatException e) {
                throw invalidNumber(position);
            }
            tokens.add(new Token(TokenType.NUMBER, numValue, null, position));
            number.setLength(0);
        }
    }

    private static List<Token> toRPN(List<Token> tokens) {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR && precedenceRule(stack.peek().op, token.op)) {
                        rpn.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        rpn.add(stack.pop());
                    }
                    if (stack.isEmpty() || stack.pop().type != TokenType.LPAREN) {
                        throw malformedExpr();
                    }
                    break;
                default:
                    throw malformedExpr();
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN || stack.peek().type == TokenType.RPAREN) {
                throw malformedExpr();
            }
            rpn.add(stack.pop());
        }
        return rpn;
    }

    private static boolean precedenceRule(Operator top, Operator current) {
        return (top.leftAssociative && top.precedence >= current.precedence)
               || (!top.leftAssociative && top.precedence > current.precedence);
    }

    private static BigDecimal evalRPN(List<Token> rpn) {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw malformedExpr();
                    }
                    BigDecimal secondOperand = stack.pop();
                    BigDecimal firstOperand = stack.pop();
                    switch (token.op) {
                        case PLUS:
                            stack.push(firstOperand.add(secondOperand));
                            break;
                        case MINUS:
                            stack.push(firstOperand.subtract(secondOperand));
                            break;
                        case MULTIPLY:
                            stack.push(firstOperand.multiply(secondOperand));
                            break;
                        case DIVIDE:
                            if (secondOperand.compareTo(BigDecimal.ZERO) == 0) {
                                throw divideByZero();
                            }
                            stack.push(divide(firstOperand, secondOperand));
                            break;
                    }
                    break;
                default:
                    throw malformedExpr();
            }
        }
        if (stack.size() != 1) {
            throw malformedExpr();
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    private static IllegalArgumentException invalidChar(char c) {
        return new IllegalArgumentException("Unexpected character '" + c + "'");
    }

    private static IllegalArgumentException invalidNumber(int position) {
        return new IllegalArgumentException("Invalid number at position " + position);
    }

    private static IllegalArgumentException malformedExpr() {
        return new IllegalArgumentException("Malformed expression");
    }

    private static IllegalArgumentException divideByZero() {
        return new IllegalArgumentException("Division by zero is not allowed");
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator forSymbol(char c) {
            switch (c) {
                case '+':
                    return PLUS;
                case '-':
                    return MINUS;
                case '*':
                    return MULTIPLY;
                case '/':
                    return DIVIDE;
                default:
                    throw new IllegalArgumentException("Unexpected operator: " + c);
            }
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

        @Override
        public String toString() {
            switch (type) {
                case NUMBER:
                    return "NUM:" + value;
                case OPERATOR:
                    return "OP:" + op;
                case LPAREN:
                    return "LPAREN";
                case RPAREN:
                    return "RPAREN";
                default:
                    return "TOKEN";
            }
        }

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Token))
                return false;
            Token t = (Token) o;
            if (!this.type.equals(t.type))
                return false;
            if (type == TokenType.NUMBER && !this.value.equals(t.value))
                return false;
            if (type == TokenType.OPERATOR && !this.op.equals(t.op))
                return false;
            return pos == t.pos;
        }

        @Override
        public int hashCode() {
            int hash = 37 * this.type.hashCode();
            if (type == TokenType.NUMBER)
                hash = 37 * hash + value.hashCode();
            if (type == TokenType.OPERATOR)
                hash = 37 * hash + op.hashCode();
            return 37 * hash + Integer.hashCode(pos);
        }
    }
}