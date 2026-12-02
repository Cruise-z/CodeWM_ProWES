import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid expression: " + e.getMessage());
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("5-2/3");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);
            if (ch == ' ') {
                pos++;
                continue;
            }
            if (ch == '(' || ch == ')' || Operator.isValidSymbol(ch)) {
                if (sb.length() > 0) {
                    addNumberToken(sb, tokens, pos);
                }
                if (ch == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                } else if (ch == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                } else {
                    Operator op = Operator.fromSymbol(ch);
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                }
                pos++;
            } else if (ch == '-' && (pos == 0 || isUnaryMinus(tokens, ch))) {
                if (sb.length() > 0) {
                    addNumberToken(sb, tokens, pos);
                }
                // Consume the next digit(s) as part of this unary number
                pos = addNegativeNumberToken(sb, input, pos);
            } else if (ch >= '0' && ch <= '9' || ch == '.') {
                if (sb.length() == 0 && ch == '.') {
                    throw new IllegalArgumentException("Invalid number format starting at position: " + pos);
                }
                sb.append(ch);
                pos++;
                if (pos == input.length() || !(Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    addNumberToken(sb, tokens, pos);
                }
            } else {
                throw new IllegalArgumentException("Unexpected token at position: " + pos);
            }
        }
        return tokens;
    }

    private static void addNumberToken(StringBuilder sb, List<Token> tokens, int pos) throws IllegalArgumentException {
        try {
            BigDecimal number = new BigDecimal(sb.toString());
            Token numberToken = new Token(TokenType.NUMBER, number, null, pos - sb.length());
            tokens.add(numberToken);
            sb.setLength(0); // clear the string builder
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number at position: " + (pos - sb.length()));
        }
    }

    private static int addNegativeNumberToken(StringBuilder sb, String input, int pos) throws IllegalArgumentException {
        if (pos + 1 >= input.length() || !Character.isDigit(input.charAt(pos + 1))) {
            throw new IllegalArgumentException("Invalid number format starting at position: " + pos);
        }
        sb.append(input.charAt(pos)); // Append the '-'
        pos++; // Move past the '-'
        while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
            sb.append(input.charAt(pos));
            pos++;
        }
        try {
            BigDecimal number = new BigDecimal(sb.toString());
            Token numberToken = new Token(TokenType.NUMBER, number, null, pos - sb.length());
            tokens.add(numberToken);
            sb.setLength(0); // clear the string builder
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number at position: " + (pos - sb.length()));
        }
        return pos;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();
        for (Token t : tokens) {
            switch (t.type) {
                case NUMBER:
                    output.add(t);
                    break;
                case LPAREN:
                    stack.push(t);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        output.add(stack.pop());
                    }
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    stack.pop(); // pop LPAREN
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && isOperator(stack.peek())
                           && compareOperators(precedence(t), precedence(stack.peek()), stack.peek())) {
                        output.add(stack.pop());
                    }
                    stack.push(t);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type");
            }
        }
        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (isOperator(top)) {
                output.add(top);
            } else {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
        }
        return output;
    }

    private static boolean compareOperators(int p1, int p2, Token top) {
        return (p1 < p2) || (p1 == p2 && isLeftAssociative(top));
    }

    private static boolean isOperator(Token top) {
        return top.type == TokenType.OPERATOR;
    }

    private static int precedence(Token top) {
        if (isOperator(top)) {
            return top.op.precedence;
        }
        return 0;
    }

    private static boolean isLeftAssociative(Token top) {
        if (isOperator(top)) {
            return top.op.leftAssociative;
        }
        return false;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token t : rpn) {
            switch (t.type) {
                case NUMBER:
                    stack.push(t.value);
                    break;
                case OPERATOR:
                    BigDecimal right = popOperand(stack, t);
                    BigDecimal left = popOperand(stack, t);
                    BigDecimal result = applyOperator(t.op, left, right);
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static BigDecimal applyOperator(Operator op, BigDecimal left, BigDecimal right) {
        switch (op) {
            case PLUS:
                return left.add(right);
            case MINUS:
                return left.subtract(right);
            case MULTIPLY:
                return left.multiply(right);
            case DIVIDE:
                return divide(left, right);
            default:
                throw new IllegalArgumentException("Unexpected operator");
        }
    }

    private static BigDecimal popOperand(Stack<BigDecimal> stack, Token op) throws IllegalArgumentException {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Missing operand for operator: " + op.pos);
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OPERATOR) && currentChar == '-';
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static boolean isValidSymbol(char ch) {
            for (Operator o : values()) {
                if (o.symbol == ch) {
                    return true;
                }
            }
            return false;
        }

        static Operator fromSymbol(char ch) {
            for (Operator o : values()) {
                if (o.symbol == ch) {
                    return o;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + ch);
        }
    }
}