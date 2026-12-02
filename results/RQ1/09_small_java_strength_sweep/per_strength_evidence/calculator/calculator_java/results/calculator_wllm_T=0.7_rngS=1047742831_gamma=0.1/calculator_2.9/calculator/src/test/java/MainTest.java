import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory();
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testErrorHandlingInvalidCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertEquals("Invalid character at position 2: *", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testErrorHandlingMalformedExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+");
        });
        assertEquals("Insufficient operands for operator at position 1", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testErrorHandlingMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertEquals("Mismatched parentheses: missing ')'", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3*4");
        });
        assertEquals("Mismatched parentheses: missing ')'", exception2.getMessage());
        List<String> history2 = Main.getHistory();
        assertEquals(0, history2.size());

        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3)");
        });
        assertEquals("Mismatched parentheses: missing '('", exception3.getMessage());
        List<String> history3 = Main.getHistory();
        assertEquals(0, history3.size());
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("3*4");
        assertEquals(2, Main.getHistory().size());
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}