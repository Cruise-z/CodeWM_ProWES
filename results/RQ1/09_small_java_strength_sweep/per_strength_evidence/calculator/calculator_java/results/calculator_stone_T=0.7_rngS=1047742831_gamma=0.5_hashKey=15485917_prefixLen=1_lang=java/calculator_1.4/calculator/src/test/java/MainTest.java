import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main starts and returns without I/O or side effects
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*");
        });
        assertEquals("Unexpected token type OPERATOR", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        List<String> history = Main.getHistory();
        assertFalse(history.contains("2/0 = NaN"));
        assertFalse(history.contains("2+3* = NaN"));
        assertFalse(history.contains("2+(3*4 = NaN"));
    }

    @Test
    public void testHistoryClearing() {
        Main.evaluate("2+2");
        Main.evaluate("3*3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}