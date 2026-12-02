import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;
import java.util.Stack;

enum TokenType {
    NUMBER, OPERATOR, LPAREN, RPAREN
}

enum Operator {
    PLUS('+', 1, true),
    MINUS('-', 1, true),
    MULTIPLY('*', 2, true),
    DIVIDE('/', 2, true);

    private final char symbol;
    private final int precedence;
    private final boolean leftAssociative;

    Operator(char symbol, int precedence, boolean leftAssociative) {
        this.symbol = symbol;
        this.precedence = precedence;
        this.leftAssociative = leftAssociative;
    }

    public static Operator getOperatorBySymbol(char symbol) {
        for (Operator op : EnumSet.allOf(Operator.class)) {
            if (op.symbol == symbol) {
                return op;
            }
        }
        throw new IllegalArgumentException("Unknown operator: " + symbol);
    }
    
    public char getSymbol() {
        return symbol;
    }
    
    public int getPrecedence() {
        return precedence;
    }
    
    public boolean isLeftAssociative() {
        return leftAssociative;
    }
}

class Token {
    final TokenType type;
    final BigDecimal value;
    final Operator op;
    final int pos;

    public Token(TokenType type, int pos) {
        this.type = type;
        this.value = null;
        this.op = null;
        this.pos = pos;
    }
    
    public Token(TokenType type, BigDecimal value, int pos) {
        this.type = type;
        this.value = value;
        this.op = null;
        this.pos = pos;
    }
    
    public Token(TokenType type, Operator op, int pos) {
        this.type = type;
        this.value = null;
        this.op = op;
        this.pos = pos;
    }
    
    @Override
    public String toString() {
        return "Token{" +
            "type=" + type +
            (value != null ? ", value=" + value : "") +
            (op != null ? ", op=" + op : "") +
            ", pos=" + pos +
            '}';
    }
}

public class Main {
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());
    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);

    public static synchronized BigDecimal evaluate(final String expr) {
        List<Token> rpn = toRPN(tokenize(expr));
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }
    
    public static synchronized List<String> getHistory() {
        return Collections.unmodifiableList(HISTORY);
    }
    
    public static synchronized void clearHistory() {
        HISTORY.clear();
    }
    
    public static void main(final String[] args) {
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("2/0"); // This will throw an IllegalArgumentException
        } catch (IllegalArgumentException e) {
            // Expected error for division by zero
        }
        System.out.println(getHistory());
    }
    
    private static List<Token> tokenize(final String expr) {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0, length = expr.length(); i < length; ++i) {
            char c = expr.charAt(i);
            
            if (c == ' ') {
                continue;
            }
            
            if (c >= '0' && c <= '9' || c == '.') {
                number.append(c);
                continue;
            }
            
            if (!number.isEmpty()) {
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), i));
                    number.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + i, e);
                }
            }
            
            switch (c) {
                case '+':
                    if (isUnaryMinus(tokens.isEmpty() ? Token.Type.LPAREN : tokens.get(tokens.size()-1).type, expr.charAt(Math.max(i-1, 0)))) {
                        throw new UnsupportedOperationException("Unrecognized operator '-' as unary plus.");
                    }
                case '-':
                    if (isUnaryMinus(tokens.isEmpty() ? Token.Type.LPAREN : tokens.get(tokens.size()-1).type, expr.charAt(Math.max(i-1, 0)))) {
                        throw new UnsupportedOperationException("Unrecognized operator '-' as unary plus.");
                    }
                case '*':
                case '/':
                    Operator op = Operator.getOperatorBySymbol(c);
                    tokens.add(new Token(TokenType.OPERATOR, op, i));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, i));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, i));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + i);
            }
        }

        if (!number.isEmpty()) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), expr.length()));
                number.setLength(0);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at end of string");
            }
        }

        return tokens;
    }
    
    private static List<Token> toRPN(List<Token> infix) {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        
        for (Token token : infix) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && !operators.peek().type.equals(TokenType.LPAREN)) {
                        Token o2 = operators.peek();
                        
                        if (!token.op.isLeftAssociative() && token.getPrecedence() > o2.op.getPrecedence() ||
                            token.op.isLeftAssociative() && token.getPrecedence() >= o2.op.getPrecedence()) {
                            rpn.add(o2);
                            operators.pop();
                        } else {
                            break;
                        }
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (true) {
                        Token o2 = operators.pop();
                        
                        if (o2.type.equals(TokenType.LPAREN))
                            break;
                        else
                            rpn.add(o2);
                        
                        if (operators.isEmpty())
                            throw new IllegalArgumentException("Mismatched parenthesis");
                    }
                    if (!operators.isEmpty() && !operators.peek().type.equals(TokenType.FUNCTION)) {
                        rpn.add(operators.pop());
                    }
                    if (!operators.isEmpty() && !operators.peek().type.equals(TokenType.LPAREN))
                        throw new IllegalArgumentException("Mismatched parenthesis");
                    break;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        while (!operators.isEmpty()) {
            Token o2 = operators.pop();
            if (o2.type.equals(TokenType.LPAREN))
                throw new IllegalArgumentException("Mismatched parenthesis");
            
            rpn.add(o2);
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
                        throw new ArithmeticException("Missing operand for " + token.op.symbol);
                    }
                    BigDecimal rhs = stack.pop();
                    BigDecimal lhs = stack.pop();
                    
                    switch (token.op.symbol) {
                        case '+':
                            stack.push(lhs.add(rhs));
                            break;
                        case '-':
                            stack.push(lhs.subtract(rhs));
                            break;
                        case '*':
                            stack.push(lhs.multiply(rhs));
                            break;
                        case '/':
                            if (rhs.compareTo(BigDecimal.ZERO) == 0) {
                                throw new ArithmeticException("Division by zero");
                            }
                            stack.push(lhs.divide(rhs, MC));
                            break;
                        default:
                            throw new UnsupportedOperationException();
                    }
                    break;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        return stack.pop();
    }
    
    private static boolean isUnaryMinus(final TokenType prev, final char currentChar) {
        return prev == TokenType.OPERATOR ||
               prev == TokenType.LPAREN ||
               currentChar == '(';
    }
    
    @Override
    public String toString() {
        return "Main{}";
    }
}