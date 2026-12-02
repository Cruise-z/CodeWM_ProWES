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
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR && precedence(stack.peek()) >= precedence(token)) {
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
                        throw mismatchedParens();
                    }
                    break;
                default:
                    throw unknownToken();
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN || stack.peek().type == TokenType.RPAREN) {
                throw mismatchedParens();
            }
            rpn.add(stack.pop());
        }
        return rpn;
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
                        throw insufficientOperands(token.op.symbol, token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op) {
                        case PLUS:
                            stack.push(a.add(b, MC));
                            break;
                        case MINUS:
                            stack.push(a.subtract(b, MC));
                            break;
                        case MULTIPLY:
                            stack.push(a.multiply(b, MC));
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw divideByZero();
                            }
                            stack.push(a.divide(b, MC));
                            break;
                    }
                    break;
                default:
                    throw unknownToken();
            }
        }
        if (stack.size() != 1) {
            throw malformedExpression();
        }
        return stack.pop();
    }

    private static int precedence(Token token) {
        return token.op != null ? token.op.precedence : -1;
    }

    private static IllegalArgumentException unknownToken() {
        return new IllegalArgumentException("Unknown token type encountered.");
    }

    private static IllegalArgumentException insufficientOperands(char op, int position) {
        return new IllegalArgumentException("Insufficient operands for the '" + op + "' operator at position " + position + ".");
    }

    private static IllegalArgumentException invalidNumber(int position) {
        return new IllegalArgumentException("Invalid number at position " + position + ".");
    }

    private static IllegalArgumentException invalidChar(char c) {
        return new IllegalArgumentException("Invalid character '" + c + "' encountered.");
    }

    private static IllegalArgumentException divideByZero() {
        return new IllegalArgumentException("Division by zero is not allowed.");
    }

    private static IllegalArgumentException mismatchedParens() {
        return new IllegalArgumentException("Mismatched parentheses detected.");
    }

    private static IllegalArgumentException malformedExpression() {
        return new IllegalArgumentException("Malformed expression, expected exactly one result.");
    }

    public static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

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
                    return "Token{NUMBER=" + value + "}";
                case OPERATOR:
                    return "Token{" + op.name() + "}";
                case LPAREN:
                    return "Token{LPAREN}";
                case RPAREN:
                    return "Token{RPAREN}";
                default:
                    return "Token{UNKNOWN}";
            }
        }
    }

    public enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    public enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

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
                    throw unknownOperator(c);
            }
        }

        static IllegalArgumentException unknownOperator(char c) {
            return new IllegalArgumentException("Unknown operator: '" + c + "'.");
        }

        @Override
        public String toString() {
            return symbol + "@" + precedence;
        }

        static class OperatorComparator implements Comparator<Operator> {
            @Override
            public int compare(Operator o1, Operator o2) {
                int precCompare = Integer.compare(o1.precedence, o2.precedence);
                if (precCompare != 0) {
                    return precCompare;
                }
                if (!o1.leftAssociative && o2.leftAssociative) {
                    return 1;
                }
                if (o1.leftAssociative && !o2.leftAssociative) {
                    return -1;
                }
                return 0;
            }
        }
    }
}