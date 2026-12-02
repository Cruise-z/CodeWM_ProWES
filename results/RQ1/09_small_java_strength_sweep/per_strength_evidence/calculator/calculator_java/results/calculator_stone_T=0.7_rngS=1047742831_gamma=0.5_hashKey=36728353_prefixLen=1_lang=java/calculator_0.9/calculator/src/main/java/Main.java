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
            evaluate("10/3");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isWhitespace(c)) {
                pos++;
                continue;
            }

            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos - numberBuffer.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (pos - numberBuffer.length()));
                    }
                    numberBuffer.setLength(0);
                }

                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.fromSymbol(c), pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (pos - numberBuffer.length()));
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        int lastPos = -1;

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);

            if (token.type == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR) {
                    Token o2 = operatorStack.peek();
                    if ((o2.op.precedence > token.op.precedence) ||
                            (o2.op.precedence == token.op.precedence && o2.op.leftAssociative)) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                    outputQueue.add(operatorStack.pop());
                }
                if (operatorStack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                }
                operatorStack.pop(); // discard '('
            }

            if (i > 0 && token.type == TokenType.OPERATOR && tokens.get(i - 1).type == TokenType.OPERATOR) {
                throw new IllegalArgumentException("Unexpected operator '" + token.op.symbol + "' at position " + token.pos);
            }

            if (i > 0 && isUnaryMinus(tokens.get(i - 1), token.op.symbol)) {
                if (token.op.symbol == '-') {
                    token.op = Operator.UNARY_MINUS;
                }
            }

            if (lastPos != -1 && token.pos - lastPos > 1) {
                throw new IllegalArgumentException("Unexpected gap between positions " + lastPos + " and " + token.pos);
            }
            lastPos = token.pos;
        }

        while (!operatorStack.isEmpty()) {
            Token token = operatorStack.pop();
            if (token.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
            }
            outputQueue.add(token);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (stack.size() < 2 && token.op != Operator.UNARY_MINUS) {
                    throw new IllegalArgumentException("Insufficient operands for operator '" + token.op.symbol + "' at position " + token.pos);
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.empty() ? BigDecimal.ZERO : stack.pop();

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
                    case UNARY_MINUS:
                        stack.push(b.negate());
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown operator '" + token.op.symbol + "' at position " + token.pos);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Evaluation error: stack size is not 1");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        enum TokenType {
            NUMBER, OPERATOR, LPAREN, RPAREN
        }

        enum Operator {
            PLUS('+', 2, true),
            MINUS('-', 2, true),
            MULTIPLY('*', 3, true),
            DIVIDE('/', 3, true),
            UNARY_MINUS('-', 4, false);

            final char symbol;
            final int precedence;
            final boolean leftAssociative;

            Operator(char symbol, int precedence, boolean leftAssociative) {
                this.symbol = symbol;
                this.precedence = precedence;
                this.leftAssociative = leftAssociative;
            }

            static Operator fromSymbol(char symbol) {
                for (Operator op : Operator.values()) {
                    if (op.symbol == symbol) {
                        return op;
                    }
                }
                throw new IllegalArgumentException("Unknown operator symbol: " + symbol);
            }
        }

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