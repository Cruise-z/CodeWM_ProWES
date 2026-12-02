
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
        return Collections.unmodifiableList(new ArrayList<>(HISTORY));
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Perform a short, deterministic demo with no I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numBuilder = new StringBuilder();
        for (int pos = 0; pos < input.length(); ++pos) {
            char c = input.charAt(pos);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numBuilder.append(c);
                if (pos + 1 == input.length() || !Character.isDigit(input.charAt(pos + 1)) && input.charAt(pos + 1) != '.') {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, pos - numBuilder.length() + 1));
                    numBuilder.setLength(0);
                }
            } else if ("()+-*/".indexOf(c) >= 0) {
                if (!numBuilder.isEmpty()) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, pos - numBuilder.length() + 1));
                    numBuilder.setLength(0);
                }
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.MINUS, pos));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, pos));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, BigDecimal.ZERO, null, pos));
                } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                    Operator op = Operator.valueOfSymbol(c);
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, op, pos));
                } else {
                    throwInvalidToken(input, pos, String.valueOf(c));
                }
            } else {
                throwInvalidToken(input, pos, String.valueOf(c));
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' &&
               (prev == null || 
                prev.type != TokenType.NUMBER && 
                !(prev.type == TokenType.OPERATOR && (prev.op == Operator.PLUS || prev.op == Operator.MINUS)));
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        
        for (Token t : tokens) {
            switch (t.type) {
                case NUMBER:
                    rpn.add(t);
                    break;
                case OPERATOR:
                    while (!operators.empty() && precedenceLevel(t.op) <= precedenceLevel(operators.peek().op)) {
                        rpn.add(operators.pop());
                    }
                    operators.push(t);
                    break;
                case LPAREN:
                    operators.push(t);
                    break;
                case RPAREN:
                    if (operators.empty())
                        throwUnmatchedParenthesis(tokens, ')', t.pos);
                    while (operators.peek().type != TokenType.LPAREN) {
                        rpn.add(operators.pop());
                        if (operators.empty())
                            throwUnmatchedParenthesis(tokens, ')', t.pos);
                    }
                    if (operators.empty())
                        throwUnmatchedParenthesis(tokens, ')', t.pos);
                    if (operators.peek().type == TokenType.LPAREN)
                        operators.pop();
                    break;
            }
        }
        while (!operators.empty()) {
            Token poppedToken = operators.pop();
            if (poppedToken.type == TokenType.LPAREN || poppedToken.type == TokenType.RPAREN)
                throwUnmatchedParenthesis(tokens, operators.isEmpty() ? '}' : '}', tokens.get(tokens.size() - 1).pos + 1);            
            rpn.add(poppedToken);
        }
        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();
        
        for (Token t : rpn) {
            switch (t.type) {
                case NUMBER:
                    operands.push(t.value);
                    break;
                case OPERATOR:
                    if (operands.size() < 2)
                        throwInvalidTokenOperation(rpn, rpn.indexOf(t), String.valueOf(t.op.symbol), 2, operands.size());

                    BigDecimal right = operands.pop();
                    BigDecimal left = operands.empty() ? BigDecimal.ZERO : operands.pop();
                    operands.push(solveOperation(left, right, t.op));
                    break;
                default:
                    throwInvalidTokenOperation(rpn, rpn.indexOf(t), String.valueOf(t.value), 2, operands.size() + 1);
            }
        }
        return operands.empty() ? BigDecimal.ZERO : operands.peek();
    }
    
    private static BigDecimal solveOperation(BigDecimal left, BigDecimal right, Operator op) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return left.add(right);
            case MINUS:
                return left.subtract(right);
            case MULTIPLY:
                return left.multiply(right);
            case DIVIDE:
                if (right.compareTo(BigDecimal.ZERO) == 0) {
                    throwDivisionByZero(op, right);
                }
                return divide(left, right);
        }
        return BigDecimal.ZERO;
    }
    
    private static BigDecimal divide(BigDecimal numerator, BigDecimal denominator) {
        return numerator.divide(denominator, 10, RoundingMode.HALF_UP);
    }
    
    private static int precedenceLevel(Operator o) {
        switch (o) {
            case PLUS:
                return 2;
            case MINUS:
                return 2;
            case MULTIPLY:
                return 4;
            case DIVIDE:
                return 4;
            default:
                throw new IllegalArgumentException("Unknown operator " + o);
        }
    }
    
    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        private Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
        MULTIPLY('*', 4, true),
        DIVIDE('/', 4, true);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator valueOfSymbol(char symbol) {
            switch (symbol) {
                case '+': 
                    return PLUS;
                case '-':
                    return MINUS;
                case '*':
                    return MULTIPLY;
                case '/': 
                    return DIVIDE;
                default: 
                    throwInvalidSymbol(symbol, String.valueOf(symbol));
            }
        }
    }
    
    private static IllegalArgumentException throwInvalidTokenOperation(
        List<Token> tokens,
        int index,
        String invalidOp,
        int expectedOps,
        int actualOps)
    {
        StringBuilder message = new StringBuilder()
            .append(String.format("Invalid operation '%s'", invalidOp));
            if (actualOps < expectedOps)
                throwInvalidToken(
                    tokens,
                    tokens.get(tokens.size() < 2 ? tokens.size() - 1 : index - 2).pos + 2,
                    String.format("Insufficient operands, expected %d, got %d.", expectedOps, actualOps)
                );
            
            if (index > 0) message.append(", previous token: ").append(tokens.get(index - 1).toString());
            if (index < tokens.size() - 2) message.append(", next token: ").append(tokens.get(index + 2).toString());

            return new IllegalArgumentException(message.toString());
    }
    
    private static IllegalArgumentException throwInvalidToken(
        List<Token> tokens,
        int index,
        String description) {

        StringBuilder message = new StringBuilder()
        .append(description + "\nInput expression: ");
        for (Token t : tokens) message.append(String.format(" (%c) '%s'", t.type.name().charAt(0), (t.value == BigDecimal.ZERO || t.op == null) ? String.valueOf(t.symbol): t.value))
                                    .append(", index: ").append(t.pos)
                                    .append(", type: ").append(t.type.name().toLowerCase());

        return new IllegalArgumentException(message.toString());
    }
    
    private static IllegalArgumentException throwInvalidSymbol(char invalidChar, String description) {
        StringBuilder message = new StringBuilder()
        .append(String.format("Invalid symbol found '%s'", description));

        return new IllegalArgumentException(message.toString());
    }
    
    private static IllegalArgumentException throwUnmatchedParenthesis(
        List<Token> tokens,
        char unmatchedSymbol,
        int index) {

        StringBuilder message = new StringBuilder()
        .append(String.format("Mismatched parenthesis '%s'", unmatchedSymbol + "\nInput expression: "));
        for (Token t : tokens) message.append(String.format(" (%c) '%s'", t.type.name().charAt(0), (t.value == BigDecimal.ZERO || t.op == null) ? String.valueOf(t.symbol): t.value))
                                    .append(", index: ").append(t.pos)
                                    .append(", type: ").append(t.type.name().toLowerCase());

        return new IllegalArgumentException(message.toString());  
    }
    
    private static IllegalArgumentException throwDivisionByZero(
        Operator invalidOp,
        BigDecimal invalidValue) {

        StringBuilder message = new StringBuilder()
        .append(String.format("Division by zero error encountered with operator '%s', value: %d", invalidOp.name().toLowerCase(), invalidValue));

        return new IllegalArgumentException(message.toString());  
    }
}