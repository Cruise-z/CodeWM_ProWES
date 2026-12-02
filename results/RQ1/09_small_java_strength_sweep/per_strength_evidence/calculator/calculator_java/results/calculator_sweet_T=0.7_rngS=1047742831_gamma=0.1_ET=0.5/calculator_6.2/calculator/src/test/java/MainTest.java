import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensuring history is fresh for each test
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorReporting() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only capture successful evaluations
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("3-(-1)");
        assertEquals(BigDecimal.valueOf(4), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3-(-1) = 4", history.get(0));
    }

    @Test
    public void testMalformedInput() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++1");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid character '+' at position 1"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-abc");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid character 'a' at position 2"));
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Mismatched right parenthesis at position 6"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Mismatched left parenthesis at position 6"));
    }
}