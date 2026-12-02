import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        // Call main to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
        // No assertion needed as main should just execute without errors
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
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10+");
        });
        assertTrue(exception.getMessage().startsWith("Malformed expression"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10*(2+3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are recorded
        assertFalse(history.contains("10/0"));
        assertFalse(history.contains("10+"));
        assertFalse(history.contains("10*(2+3"));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+10");
        assertEquals(BigDecimal.valueOf(5), result);
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("-5+10 = 5", history.get(2));
    }
}