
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
        String historyRecord = expr + " = " + result.toPlainString();
        HISTORY.add(historyRecord);
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(new ArrayList<>(HISTORY));
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Perform a short, deterministic demo
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int pos = 0; pos < input.length(); pos++) {
            char c = input.charAt(pos);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                if (!numberBuffer.isEmpty() && (isLastTokenOperator(tokens.get(tokens.size() - 1)) || tokens.get(tokens.size() - 1).type == TokenType.LPAREN)) {
                    tokens.add(Token.ofOperator(Operator.MINUS, pos));
                    numberBuffer.setLength(0);
                }
                numberBuffer.append(c);
                continue;
            }
            if (!numberBuffer.isEmpty()) {
                try {
                    tokens.add(Token.ofNumber(new BigDecimal(numberBuffer.toString()), numberBuffer.length() + pos - input.indexOf(numberBuffer.toString())));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number: " + numberBuffer.toString(), e);
                }
                numberBuffer.setLength(0);
            }
            switch (c) {
                case '+':
                    tokens.add(Token.ofOperator(Operator.PLUS, pos));
                    break;
                case '-':
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                        numberBuffer.append(c); // Start a negative number
                    } else {
                        tokens.add(Token.ofOperator(Operator.MINUS, pos));
                    }
                    break;
                case '*':
                    tokens.add(Token.ofOperator(Operator.MULTIPLY, pos));
                    break;
                case '/':
                    tokens.add(Token.ofOperator(Operator.DIVIDE, pos));
                    break;
                case '(':
                    tokens.add(Token.ofLPAREN(pos));
                    break;
                case ')':
                    tokens.add(Token.ofRPAREN(pos));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid character at position " + pos + ": " + c);
            }
        }
        if (!numberBuffer.isEmpty()) {
            try {
                tokens.add(Token.ofNumber(new BigDecimal(numberBuffer.toString()), numberBuffer.length() + input.lastIndexOf(numberBuffer.toString())));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number: " + numberBuffer.toString(), e);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || !prev.type.equals(TokenType.NUMBER) && (prev.type.equals(TokenType.LPAREN) || isLastTokenOperator(prev));
    }

    private static boolean isLastTokenOperator(Token token) {
        return token != null && token.type.equals(TokenType.OPERATOR);
    }


    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    Operator currentOp = token.getOp();
                    while (!operators.empty() && operators.peek().getType().equals(TokenType.OPERATOR) &&
                            ((currentOp.getLeftAssociative() && currentOp.getPrecedence() <= operators.peek().getOp().getPrecedence())
                                    || currentOp.getPrecedence() < operators.peek().getOp().getPrecedence())) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    if (operators.empty())
                        throw new IllegalArgumentException("Mismatched parentheses: no matching open parenthesis for close parenthesis at position " + token.getPos());
                    while (operators.peek().getType().equals(TokenType.OPERATOR) || operators.peek().getType().equals(TokenType.LPAREN)) {
                        if (operators.peek().getType().equals(TokenType.LPAREN)) {
                            break;
                        } else if (operators.empty())
                            throw new IllegalArgumentException("Mismatched parentheses: no matching open parenthesis for close parenthesis at position " + token.getPos());
                        rpn.add(operators.pop());
                    }
                    if (operators.empty())
                        throw new IllegalArgumentException("Mismatched parentheses: no matching open parenthesis for close parenthesis at position " + token.getPos());
                    if (operators.peek().getType().equals(TokenType.LPAREN))
                        operators.pop();
                    else
                        throw new IllegalArgumentException("Mismatched parentheses: no matching open parenthesis for close parenthesis at position " + token.getPos());
                    break;
            }
        }
        while (!operators.empty())
            rpn.add(operators.pop());

        return rpn;
    }


    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();
        for (Token t : rpn) {
            switch (t.getType()) {
                case NUMBER:
                    operands.add(t.getValue());
                    break;
                case OPERATOR:
                    if (operands.empty())
                        throw new IllegalArgumentException("Invalid arithmetic expression: insufficient number of operands");
                    if (t.getOp() == Operator.UNMINUS)
                        operands.add(operands.pop().negate());
                    else if (t.getOp() == Operator.PLUS)
                        operands.add(operands.pop().add(operands.pop()));
                    else if (t.getOp() == Operator.MINUS) {
                        BigDecimal first = operands.pop();
                        operands.add(operands.pop().subtract(first));
                    } else if (t.getOp() == Operator.MULTIPLY) {
                        operands.add(operands.pop().multiply(operands.pop()));
                    } else if (t.getOp() == Operator.DIVIDE) {
                        BigDecimal first = operands.pop();
                        operands.add(divide(operands.pop(), first));
                    } else if (t.getOp() == Operator.UNMINUS)
                        operands.add(operands.pop().negate());
                    else throw new IllegalArgumentException("Unknown operator " + t.getOp() + "at position " + t.getPos());
            }
        }
        return operands.empty() ? BigDecimal.ZERO : operands.peek();
    }


    private static BigDecimal divide(BigDecimal dividend, BigDecimal divisor) {
        if (divisor.equals(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Division by zero");
        }
        return dividend.divide(divisor, 10, RoundingMode.HALF_UP);
    }


    static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        private Token(TokenType type, BigDecimal value, int pos, Operator op) {
            this.type = type;
            this.value = value;
            this.pos = pos;
            this.op = op;
        }

        static Token ofLPAREN(int pos) {
            return new Token(TokenType.LPAREN, BigDecimal.ZERO, pos, null);
        }

        static Token ofRPAREN(int pos) {
            return new Token(TokenType.RPAREN, BigDecimal.ZERO, pos, null);
        }

        static Token ofOperator(Operator o, int pos) {
            return new Token(TokenType.OPERATOR, BigDecimal.ZERO, pos, o);
        }

        static Token ofNumber(BigDecimal bd, int pos) {
            return new Token(TokenType.NUMBER, bd, pos, null);
        }


        TokenType getType() {
            return type;
        }


        Operator getOp() {
            return op;
        }


        BigDecimal getValue() {
            return value;
        }


        int getPos() {
            return pos;
        }
    }


    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }


    enum Operator {
        PLUS('+', 2, true, "+"),
        MINUS('-', 2, true, "-"),
        MULTIPLY('*', 3, true, "*"),
        DIVIDE('/', 3, true, "/");

        private final int precedence;
        private final char symbol;
        private final boolean leftAssociative;
        private final String str;

        Operator(char s, int prec, boolean assocLeft, String str) {
            symbol = s;
            precedence = prec;
            leftAssociative = assocLeft;
            this.str = str;
        }


        char getSymbol() {
            return symbol;
        }


        String getStringRepresantion() {
            return this.str;
        }


        int getPrecedence() {
            return precedence;
        }


        boolean isLeftAssociative() {
            return leftAssociative;
        }
    }
}