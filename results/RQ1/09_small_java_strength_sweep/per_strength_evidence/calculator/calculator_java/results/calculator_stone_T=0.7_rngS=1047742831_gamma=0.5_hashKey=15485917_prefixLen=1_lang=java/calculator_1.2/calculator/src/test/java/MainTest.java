import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main starts and returns without I/O or side effects that break determinism.
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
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
            Main.evaluate("1/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected character '*'"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are recorded
        assertFalse(history.contains("1/0 = NaN"));
        assertFalse(history.contains("2+*3 = NaN"));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertEquals(4, history.size());

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);

        result = Main.evaluate("2+-3");
        assertEquals(new BigDecimal("-1"), result);

        result = Main.evaluate("-(2+3)");
        assertEquals(new BigDecimal("-5"), result);

        List<String> history = Main.getHistory();
        assertEquals(7, history.size());
        assertEquals("-2+3 = 1", history.get(4));
        assertEquals("2+-3 = -1", history.get(5));
        assertEquals("-(2+3) = -5", history.get(6));
    }
}