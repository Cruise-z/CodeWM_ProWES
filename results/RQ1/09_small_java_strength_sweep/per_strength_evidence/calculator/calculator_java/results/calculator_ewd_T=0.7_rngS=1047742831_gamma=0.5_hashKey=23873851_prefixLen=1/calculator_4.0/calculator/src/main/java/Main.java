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
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int position = 0;
        while (position < input.length()) {
            char current = input.charAt(position);
            if (Character.isWhitespace(current)) {
                position++;
                continue;
            } else if (Character.isDigit(current) || current == '.') {
                int startPos = position;
                while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                    position++;
                }
                try {
                    BigDecimal number = new BigDecimal(input.substring(startPos, position));
                    tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos, e);
                }
            } else if (Operator.getSymbolMap().containsKey(current)) {
                Operator operator = Operator.getSymbolMap().get(current);
                boolean unary = position == 0 || isUnaryMinus(tokens.get(tokens.size() - 1), current);
                tokens.add(new Token(TokenType.OPERATOR, null, unary ? operator.getUnaryOp() : operator.getOp(), position));
                position++;
            } else if (current == '(' || current == ')') {
               TokenType type = current == '(' ? TokenType.LPAREN : TokenType.RPAREN;
                tokens.add(new Token(type, null, null, position));
                position++;
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + position);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char current) {
        return prev != null && (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        int position = 0;
        while (position < tokens.size()) {
            Token token = tokens.get(position);
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR
                           && (stack.peek().op.getPrecedence() > token.op.getPrecedence()
                           || (stack.peek().op.getPrecedence() == token.op.getPrecedence() && token.op.isLeftAssociative()))) {
                        output.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        if (stack.peek().type == TokenType.OPERATOR) {
                            output.add(stack.pop());
                        } else {
                            throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                        }
                    }
                    if (stack.isEmpty() || stack.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                    break;
            }
            position++;
        }

        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.OPERATOR) {
                output.add(stack.pop());
            } else {
                throw new IllegalArgumentException("Mismatched parenthesis near position " + position);
            }
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        int position = 0;
        while (position < rpn.size()) {
            Token token = rpn.get(position);
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < token.op.getMinOperands()) {
                        throw new IllegalArgumentException("Insufficient arguments for operation at position " + token.pos);
                    }
                    BigDecimal operand1 = stack.pop();
                    BigDecimal operand2 = stack.isEmpty() ? BigDecimal.ZERO : stack.pop();
                    stack.push(evaluateOperation(token.op, operand1, operand2));
                    break;
            }
            position++;
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal evaluateOperation(Operator operator, BigDecimal operand1, BigDecimal operand2) {
        switch (operator) {
            case PLUS:
                return operand1.add(operand2, MC);
            case MINUS:
                return operand2.subtract(operand1, MC);
            case MULTIPLY:
                return operand1.multiply(operand2, MC);
            case DIVIDE:
                return divide(operand2, operand1);
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + operator);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Attempted division by zero");
        }
        return a.divide(b, MC.getPrecision(), MC.getRoundingMode());
    }

    private static final class Token {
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
            return "Token[type=" + type + ", value=" + value + ", op=" + op + "]";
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

        private static final Operator PLUS_OP = new Operator('+', 2, false);
        private static final Operator MINUS_OP = new Operator('-', 2, false);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public Operator getUnaryOp() {
            switch (this) {
                case PLUS:
                    return Operator.PLUS_OP;
                case MINUS:
                    return Operator.MINUS_OP;
                default:
                    throw new UnsupportedOperationException("No unary equivalent for: " + this);
            }
        }

        public Operator getOp() {
            return this;
        }

        public int getPrecedence() {
            return precedence;
        }

        public int getMinOperands() {
            return leftAssociative ? 2 : 2;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }

        public char getSymbol() {
            return symbol;
        }

        public static java.util.Map<Character, Operator> getSymbolMap() {
            return java.util.EnumSet.allOf(Operator.class)
                    .stream()
                    .collect(java.util.stream.Collectors.toMap(Operator::getSymbol, op -> op));
        }

        @Override
        public String toString() {
            return "Operator[" + symbol + "]";
        }
    }
}