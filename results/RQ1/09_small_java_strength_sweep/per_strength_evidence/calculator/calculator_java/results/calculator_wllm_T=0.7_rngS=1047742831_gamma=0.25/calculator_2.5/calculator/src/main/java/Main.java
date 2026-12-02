import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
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
        // Deterministic demo evaluating fixed expressions (no I/O)
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);

            switch (currentChar) {
                case ' ':
                    // Ignore spaces
                    break;
                case '+':
                case '-':
                case '*':
                case '/':
                case '(':
                case ')':
                    addNumberIfPresent(numberBuffer, tokens, pos);
                    addOperatorOrParenthesis(currentChar, tokens, pos);
                    break;
                case '0': case '1': case '2': case '3': case '4':
                case '5': case '6': case '7': case '8': case '9':
                case '.':
                    numberBuffer.append(currentChar);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + pos);
            }
            pos++;
        }
        addNumberIfPresent(numberBuffer, tokens, pos);

        return tokens;
    }

    private static void addOperatorOrParenthesis(char currentChar, List<Token> tokens, int pos) {
        TokenType type = switch (currentChar) {
            case '+', '-', '*', '/' -> TokenType.OPERATOR;
            case '(' -> TokenType.LPAREN;
            case ')' -> TokenType.RPAREN;
            default -> throw new IllegalArgumentException("Unexpected character '" + currentChar + "' at position " + pos);
        };

        tokens.add(new Token(type, null, Operator.fromSymbol(currentChar), pos));
    }

    private static void addNumberIfPresent(StringBuilder numberBuffer, List<Token> tokens, int pos) {
        if (numberBuffer.length() > 0) {
            try {
                BigDecimal value = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, value, null, pos));
                numberBuffer.setLength(0);  // Clear the buffer
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + pos, e);
            }
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty()) {
                        Token top = operators.peek();
                        if (top.type != TokenType.OPERATOR ||
                            token.op.precedence > top.op.precedence ||
                            (token.op.precedence == top.op.precedence && token.op.leftAssociative)) {
                            break;
                        }
                        output.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty()) {
                        Token top = operators.peek();
                        if (top.type == TokenType.LPAREN) {
                            operators.pop(); // Pop left parenthesis
                            break;
                        }
                        output.add(operators.pop());
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }

        while (!operators.isEmpty()) {
            Token top = operators.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }

        return output;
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
                        throw new IllegalArgumentException("Invalid expression at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    });
                    break;
                default:
                    throw new IllegalArgumentException("Invalid token type " + token.type + " at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression at position " + rpn.get(rpn.size() - 1).pos);
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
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

        char symbol;
        int precedence;
        boolean leftAssociative;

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
            throw new IllegalArgumentException("Invalid operator symbol '" + symbol + "'");
        }
    }
}