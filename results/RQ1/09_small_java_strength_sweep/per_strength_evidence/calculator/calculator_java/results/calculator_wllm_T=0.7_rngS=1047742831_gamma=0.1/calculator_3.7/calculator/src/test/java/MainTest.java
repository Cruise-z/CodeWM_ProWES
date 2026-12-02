
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test to ensure determinism
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Verify that main does not throw exceptions and returns quickly
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)+5");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)*5");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)/5");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Verify that failed evaluations are not recorded in history
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testUnaryMinusHandling() {
        BigDecimal result = Main.evaluate("3-(-2)");
        assertEquals(new BigDecimal("5"), result);
        List<String> history = Main.getHistory();
        assertEquals("3-(-2) = 5", history.get(0));
    }

    @Test
    public void testMalformedInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++2");
        });
        assertTrue(exception.getMessage().contains("Invalid character at position: 1"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-");
        });
        assertTrue(exception.getMessage().contains("Insufficient operands for operator at position: 1"));
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+2");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+");
        });
        assertTrue(exception.getMessage().contains("Unexpected token"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+(5*(2-3))");
        });
        assertFalse(exception.getMessage().contains("Mismatched parentheses"));
    }
}