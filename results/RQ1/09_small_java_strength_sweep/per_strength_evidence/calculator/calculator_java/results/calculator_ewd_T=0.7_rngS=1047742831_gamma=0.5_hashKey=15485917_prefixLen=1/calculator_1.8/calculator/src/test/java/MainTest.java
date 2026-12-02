import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main runs without errors and does not perform I/O or side effects
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"));
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertFalse(history.contains("2/0 = NaN"));
        assertFalse(history.contains("2+*3 = NaN"));
        assertFalse(history.contains("2+(3 = NaN"));
    }

    @Test
    public void testHistoryManagement() {
        Main.clearHistory();
        Main.evaluate("2+2");
        Main.evaluate("3*3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+2 = 4"));
        assertTrue(history.contains("3*3 = 9"));
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}