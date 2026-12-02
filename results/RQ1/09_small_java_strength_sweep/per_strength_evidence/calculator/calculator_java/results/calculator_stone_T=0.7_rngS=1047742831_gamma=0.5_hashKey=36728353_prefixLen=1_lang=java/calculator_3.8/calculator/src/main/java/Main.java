import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }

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
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                if (number.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, pos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + pos);
                    }
                    number.setLength(0);
                }

                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Operator op = Operator.bySymbol(c);
                        if (op == null) {
                            throw new IllegalArgumentException("Unexpected operator '" + c + "' at position " + pos);
                        }
                        tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    case ' ':
                        // ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + pos);
                }
            }
            pos++;
        }

        if (number.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, pos));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + pos);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);

            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.empty()) {
                        Token o2 = operators.peek();
                        if (o2.type == TokenType.OPERATOR &&
                            ((opIsLeftAssoc(token.op) && token.op.precedence <= o2.op.precedence) ||
                             (opIsLeftAssoc(token.op) && token.op.precedence < o2.op.precedence))) {
                            output.add(operators.pop());
                        } else {
                            break;
                        }
                    }
                    if (isUnaryMinus(tokens.get(i - 1), input.charAt(tokens.get(i).pos))) {
                        if (tokens.get(i).op == Operator.MINUS) {
                            tokens.get(i).op = Operator.UNARY_MINUS;
                        } else {
                            throw new IllegalArgumentException("Unexpected operator '" + tokens.get(i).op.symbol +
                                                           "' at position " + tokens.get(i).pos + ": expected '-'");
                        }
                    }
                    operators.push(tokens.get(i));
                    break;
                case LPAREN:
                    operators.push(tokens.get(i));
                    break;
                case RPAREN:
                    while (!operators.empty()) {
                        Token o2 = operators.pop();
                        if (o2.type == TokenType.LPAREN) {
                            break;
                        } else {
                            output.add(o2);
                        }
                    }
                    if (operators.empty() || operators.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                    operators.pop(); // discard left parenthesis
                    break;
            }
        }

        while (!operators.empty()) {
            if (operators.peek().type == TokenType.LPAREN || operators.peek().type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + operators.peek().pos);
            }
            output.add(operators.pop());
        }

        return output;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || (prev.type == TokenType.OPERATOR && opIsLeftAssoc(prev.op))
                || prev.type == TokenType.LPAREN) {
            return true;
        }
        return false;
    }

    private static boolean opIsLeftAssoc(Operator op) {
        return op.leftAssociative;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operands.push(token.value);
                    break;
                case OPERATOR:
                    BigDecimal b = operands.pop();
                    if (operands.isEmpty()) {
                        throw new IllegalArgumentException("Unexpected end of expression");
                    }
                    BigDecimal a = operands.pop();

                    BigDecimal result;
                    switch (token.op) {
                        case PLUS:
                            result = a.add(b);
                            break;
                        case MINUS:
                            result = a.subtract(b);
                            break;
                        case MULTIPLY:
                            result = a.multiply(b);
                            break;
                        case DIVIDE:
                            try {
                                result = divide(a, b);
                            } catch (ArithmeticException e) {
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            break;
                        case UNARY_MINUS:
                            // Handle unary minus
                            operands.push(a); // push the operand again
                            b = b.negate();
                            continue; // skip the rest and handle next token
                        default:
                            throw new IllegalStateException("Unexpected operator " + token.op.symbol +
                                                          " at position " + token.pos);
                    }
                    operands.push(result);
                    break;
            }
        }

        if (operands.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of expression");
        }

        return operands.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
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

        static Operator bySymbol(char symbol) {
            for (Operator o : Operator.values()) {
                if (o.symbol == symbol) {
                    return o;
                }
            }
            return null;
        }
    }
}