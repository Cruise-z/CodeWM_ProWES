import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    
    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        
        String historyEntry = expr + " = " + result.toPlainString();
        HISTORY.add(historyEntry);
        
        return result;
    }
    
    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }
    
    public static void clearHistory() {
        HISTORY.clear();
    }
    
    public static void main(String[] args) {
        // Deterministic demo without I/O or side effects
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Ignore exceptions for demonstration purposes
        }
    }
    
    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;
        
        while (pos < input.length()) {
            char ch = input.charAt(pos);
            
            if (Character.isWhitespace(ch)) {
                pos++;
                continue;
            }
            
            if (sb.length() > 0 && (Character.isDigit(ch) || ch == '.')) {
                if (!Character.isDigit(ch) && sb.toString().contains(".")) {
                    throw new IllegalArgumentException("Invalid number format");
                }
            } else {
                if (sb.length() > 0) {
                    String numStr = sb.toString();
                    sb.setLength(0);
                    
                    BigDecimal number;
                    try {
                        number = new BigDecimal(numStr);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number format", e);
                    }
                    
                    tokens.add(new Token(TokenType.NUMBER, number, null, pos));
                }
            }
            
            if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
            } else if ("+-*/".indexOf(ch) >= 0) {
                Operator op = Operator.get(ch);
                if (isUnaryMinus(tokens, ch)) {
                    op = Operator.UNARY_MINUS;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
            } else {
                if (!Character.isDigit(ch) && ch != '.') {
                    throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                }
                sb.append(ch);
            }
            pos++;
        }
        
        if (sb.length() > 0) {
            BigDecimal number;
            try {
                number = new BigDecimal(sb.toString());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number format", e);
            }
            tokens.add(new Token(TokenType.NUMBER, number, null, pos));
        }
        
        return tokens;
    }
    
    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();
        
        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                Operator thisOp = token.op;
                
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                       Operator.getPrecedence(stack.peek().op) >= Operator.getPrecedence(thisOp) &&
                       Operator.isLeftAssociative(thisOp) == Operator.isLeftAssociative(stack.peek().op) && 
                       Operator.getPrecedence(stack.peek().op) == Operator.getPrecedence(thisOp)) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                boolean hasMatchingParentheses = false;
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                    hasMatchingParentheses = true;
                }
                if (!stack.isEmpty() && stack.peek().type == TokenType.LPAREN) {
                    stack.pop(); // Pop matching LPAREN
                    hasMatchingParentheses = true;
                }
                if (!hasMatchingParentheses) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }
        
        while (!stack.isEmpty()) {
            Token top = stack.pop();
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
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (token.op == Operator.UNARY_MINUS) {
                    BigDecimal operand = popOperand(token, stack, 1);
                    stack.push(operand.negate());
                } else {
                    BigDecimal operand2 = popOperand(token, stack, 2);
                    BigDecimal operand1 = popOperand(token, stack, 1);
                    
                    switch (token.op) {
                        case PLUS:
                            stack.push(operand1.add(operand2));
                            break;
                        case MINUS:
                            stack.push(operand1.subtract(operand2));
                            break;
                        case MULTIPLY:
                            stack.push(operand1.multiply(operand2));
                            break;
                        case DIVIDE:
                            stack.push(divide(operand1, operand2, token.pos));
                            break;
                        case UNARY_MINUS:
                            break; // Should never reach here
                        default:
                            throw new IllegalArgumentException("Unexpected operator at position " + token.pos);
                    }
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }
        
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }
        
        return stack.pop();
    }
    
    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (currentChar != '-' || tokens.isEmpty()) {
            return false;
        }
        
        Token lastToken = tokens.get(tokens.size() - 1);
        
        return (lastToken.type == TokenType.OPERATOR ||
                lastToken.type == TokenType.LPAREN ||
                tokens.isEmpty());
    }
    
    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
    
    private static BigDecimal divide(BigDecimal a, BigDecimal b, int pos) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero at position " + pos);
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
    
    private static BigDecimal popOperand(Token token, Stack<BigDecimal> stack, int expectedIndex) {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Missing operand for operator '" + token.op + "' at position " + token.pos);
        }
        return stack.pop();
    }
    
    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }
    
    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true),
        UNARY_MINUS('-', 1, true); // Treat unary minus same as binary in terms of parsing
        
        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;
        
        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
        
        public static Operator get(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol");
        }
        
        public static int getPrecedence(Operator op) {
            return op.precedence;
        }
        
        public static boolean isLeftAssociative(Operator op) {
            return op.leftAssociative;
        }
    }
    
    static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;
        
        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }
}