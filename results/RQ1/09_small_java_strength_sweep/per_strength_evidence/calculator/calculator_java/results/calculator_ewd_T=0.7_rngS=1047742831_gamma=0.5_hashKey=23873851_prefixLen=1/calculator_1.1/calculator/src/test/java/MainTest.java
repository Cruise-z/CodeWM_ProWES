import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMainBootstrap() {
        // Call Main.main to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
        // Verify history is empty after deterministic demo
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0+(3*2)");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Verify only successful evaluations are recorded in history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Previous successful evaluations
    }

    @Test
    void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");
        List<String> historyBeforeClear = Main.getHistory();
        assertEquals(4, historyBeforeClear.size()); // Previous evaluations plus new ones

        Main.clearHistory();
        List<String> historyAfterClear = Main.getHistory();
        assertTrue(historyAfterClear.isEmpty());
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-1+2");
        assertEquals(BigDecimal.valueOf(1), result);
        List<String> history = Main.getHistory();
        assertEquals(5, history.size()); // Previous evaluations plus new one
        assertEquals("-1+2 = 1", history.get(4));

        result = Main.evaluate("3*-4");
        assertEquals(BigDecimal.valueOf(-12), result);
        history = Main.getHistory();
        assertEquals(6, history.size()); // Previous evaluations plus new one
        assertEquals("3*-4 = -12", history.get(5));
    }
}