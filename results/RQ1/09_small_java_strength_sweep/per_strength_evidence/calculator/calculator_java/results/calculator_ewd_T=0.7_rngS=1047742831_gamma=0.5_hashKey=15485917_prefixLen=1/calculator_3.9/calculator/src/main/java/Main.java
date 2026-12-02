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
                        Token opToken = new Token(TokenType.OPERATOR, Operator.forSymbol(c), null, i);
                        tokens.add(opToken);
                        break;
                    case '(':
                    case ')':
                        TokenType tokenType = c == '(' ? TokenType.LPAREN : TokenType.RPAREN;
                        Token parenToken = new Token(tokenType, null, c, i);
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

    private static IllegalArgumentException invalidChar(char c) {
        return new IllegalArgumentException("Invalid character '" + c + "'");
    }

    private static IllegalArgumentException invalidNumber(int pos) {
        return new IllegalArgumentException("Invalid number at position " + pos);
    }

    private static IllegalArgumentException unexpectedToken(char c, int index) {
        return new IllegalArgumentException("Unexpected token '" + c + "' at position " + index);
    }

    private static IllegalArgumentException unmatchedParentheses(int pos) {
        return new IllegalArgumentException("Unmatched parenthesis at position " + pos);
    }

    private static IllegalArgumentException unexpectedEOF(int pos) {
        return new IllegalArgumentException("Unexpected end of expression at position " + pos);
    }

    private static IllegalArgumentException unexpectedTokenSequence(char c, char prev, int index) {
        return new IllegalArgumentException("Unexpected token '" + c + "' after '" + prev + "' at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterOperator(Operator lastOperator, int index) {
        return new IllegalArgumentException("Unexpected end of expression after '" + lastOperator.symbol + "' at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterLeftParentheses(int pos) {
        return new IllegalArgumentException("Unexpected end of expression after '(' at position " + pos);
    }

    private static IllegalArgumentException unexpectedRightParentheses(int pos) {
        return new IllegalArgumentException("Unexpected ')' at position " + pos);
    }

    private static IllegalArgumentException unexpectedEOFInsideNumber(String current) {
        return new IllegalArgumentException("Unexpected end of expression inside number '" + current + "'");
    }

    private static IllegalArgumentException unexpectedEOFAfterOperatorAtEnd(char c, int index) {
        return new IllegalArgumentException("Unexpected end of expression after '" + c + "' at end of expression at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterLeftParenthesesAtEnd(int pos) {
        return new IllegalArgumentException("Unexpected end of expression after '(' at end of expression at position " + pos);
    }

    private static IllegalArgumentException unexpectedEOFAfterOperatorWithLeftParenthesesAtEnd(char c, int index, int leftPos) {
        return new IllegalArgumentException("Unexpected end of expression after '" + c + "' with unmatched '(' at position " + leftPos + " and end of expression at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterOperatorWithLeftParenthesesAtEnd(char c, int index, int leftPos, char leftParen) {
        return new IllegalArgumentException("Unexpected end of expression after '" + c + "' with unmatched '" + leftParen + "' at position " + leftPos + " and end of expression at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterOperatorWithLeftParenthesesAtEnd(char c, int index, int leftPos, char leftParen, char rightParen) {
        return new IllegalArgumentException("Unexpected end of expression after '" + c + "' with unmatched '" + leftParen + "' and '" + rightParen + "' at positions " + leftPos + " and end of expression at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterOperatorWithLeftParenthesesAtEnd(char c, int index, int leftPos, char leftParen, char rightParen, char unexpectedToken) {
        return new IllegalArgumentException("Unexpected end of expression after '" + c + "' with unmatched '" + leftParen + "' and '" + rightParen + "' and token '" + unexpectedToken + "' at positions " + leftPos + " and end of expression at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterOperatorWithLeftParenthesesAtEnd(char c, int index, int leftPos, char leftParen, char rightParen, char unexpectedToken, int unexpectedPos) {
        return new IllegalArgumentException("Unexpected end of expression after '" + c + "' with unmatched '" + leftParen + "' and '" + rightParen + "' and token '" + unexpectedToken + "' at positions " + leftPos + ", " + unexpectedPos + " and end of expression at position " + index);
    }

    private static IllegalArgumentException unexpectedEOFAfterOperatorWithLeftParenthesesAtEnd(char c, int index, int leftPos, char leftParen, char rightParen, char unexpectedToken, int unexpectedPos, char expectedToken) {
        return new IllegalArgumentException("Unexpected end of expression after '" + c + "' with unmatched '" + leftParen + "' and '" + rightParen + "' and token '" + unexpectedToken + "' instead of '" + expectedToken + "' at positions " + leftPos + ", " + unexpectedPos + " and end of expression at position " + index);
    }


    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR && precedenceComparator.compare(token.op, stack.peek().op) <= 0) {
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
                    if (!stack.isEmpty() && stack.peek().type == TokenType.LPAREN) {
                        stack.pop(); // remove '('
                    } else {
                        throw unmatchedParentheses(token.pos);
                    }
                    break;
                default:
                    throw invalidChar(token.op.symbol);
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN) {
                throw unmatchedParentheses(stack.peek().pos);
            }
            rpn.add(stack.pop());
        }
        return rpn;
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
                        throw invalidNumber(token.pos);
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
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            stack.push(divide(a, b));
                            break;
                        default:
                            throw invalidChar(token.op.symbol);
                    }
                    break;
                default:
                    throw invalidChar(token.op.symbol);
            }
        }
        if (stack.size() != 1) {
            throw invalidNumber(-1);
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

        Token(TokenType type, Operator op, BigDecimal value, int pos) {
            if (type == TokenType.NUMBER && value == null) {
                throw invalidNumber(pos);
            }
            if ((type == TokenType.OPERATOR && op == null) || (type == TokenType.NUMBER && value != null)) {
                throw invalidChar((op != null ? op.symbol : '\0'));
            }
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

        static Operator forSymbol(char symbol) {
            for (Operator o : Operator.values()) {
                if (o.symbol == symbol) {
                    return o;
                }
            }
            throw invalidChar(symbol);
        }

        static IllegalArgumentException invalidChar(char c) {
            return Main.invalidChar(c);
        }

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        @Override
        public String toString() {
            return String.valueOf(symbol);
        }

        static class PrecedenceComparator implements Comparator<Operator>, java.io.Serializable {
            private PrecedenceComparator() {}

            private static class PrecedenceComparatorHolder {
                public static final PrecedenceComparator INSTANCE = new PrecedenceComparator();
            }

            @Override
            public int compare(Operator o1, Operator o2) {
                int cmp = Integer.compare(o1.precedence, o2.precedence);
                if (cmp == 0) {
                    if (!o1.leftAssociative && o2.leftAssociative) {
                        cmp = 1;
                    } else if (!o1.leftAssociative && !o2.leftAssociative) {
                        cmp = 0;
                    }
                }
                return cmp;
            }
        }

        static PrecedenceComparator getComparator() {
            return PrecedenceComparatorHolder.INSTANCE;
        }
    }
    
    private static final Operator.PrecedenceComparator precedenceComparator = Operator.getComparator();
}