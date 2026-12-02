import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);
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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5/0");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int position = 0;
        while (position < input.length()) {
            char c = input.charAt(position);
            if (c == ' ') {
                position++;
                continue;
            }
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                Operator operator = Operator.fromSymbol(c);
                tokens.add(new Token(TokenType.OPERATOR, null, operator, position));
                position++;
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, position));
                position++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, position));
                position++;
            } else if (Character.isDigit(c) || c == '.') {
                int startPos = position;
                while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                    position++;
                }
                String numberStr = input.substring(startPos, position);
                try {
                    BigDecimal number = new BigDecimal(numberStr);
                    tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos + ": " + e.getMessage());
                }
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + position + ": " + c);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            if (token.type == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                       (stack.peek().op.precedence > token.op.precedence ||
                        (stack.peek().op.precedence == token.op.precedence && token.op.leftAssociative))) {
                    outputQueue.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    if (stack.peek().type == TokenType.OPERATOR) {
                        outputQueue.add(stack.pop());
                    } else {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                }
                if (stack.isEmpty() || stack.pop().type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                }
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN || stack.peek().type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + stack.pop().pos);
            }
            outputQueue.add(stack.pop());
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal operand2 = stack.pop();
                BigDecimal operand1 = stack.pop();
                switch (token.op) {
                    case PLUS:
                        stack.push(operand1.add(operand2, MC));
                        break;
                    case MINUS:
                        stack.push(operand1.subtract(operand2, MC));
                        break;
                    case MULTIPLY:
                        stack.push(operand1.multiply(operand2, MC));
                        break;
                    case DIVIDE:
                        if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero at position " + token.pos);
                        }
                        stack.push(divide(operand1, operand2));
                        break;
                    default:
                        throw new UnsupportedOperationException("Unexpected operator at position " + token.pos);
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: leftover elements in evaluation stack");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OPERATOR) {
            return currentChar == '-';
        }
        return false;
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

        static Operator fromSymbol(char symbol) {
            for (Operator operator : Operator.values()) {
                if (operator.symbol == symbol) {
                    return operator;
                }
            }
            throw new IllegalArgumentException("Unexpected operator symbol: " + symbol);
        }
    }
}