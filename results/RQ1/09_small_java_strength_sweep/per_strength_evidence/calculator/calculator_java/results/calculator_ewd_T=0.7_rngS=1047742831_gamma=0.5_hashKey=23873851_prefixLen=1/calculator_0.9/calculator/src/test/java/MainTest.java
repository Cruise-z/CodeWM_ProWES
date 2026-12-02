import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMainBootstrap() {
        // Call Main.main to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
        // Verify that history is empty after bootstrap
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
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+a");
        });
        assertTrue(exception.getMessage().contains("Unexpected character 'a'"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are recorded
    }

    @Test
    void testClearHistory() {
        Main.evaluate("5-2");
        Main.evaluate("3*3");
        List<String> historyBeforeClear = Main.getHistory();
        assertEquals(4, historyBeforeClear.size());

        Main.clearHistory();
        List<String> historyAfterClear = Main.getHistory();
        assertTrue(historyAfterClear.isEmpty());
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        List<String> history = Main.getHistory();
        assertEquals(5, history.size());
        assertEquals("-5+3 = -2", history.get(4));
    }

    @Test
    void testComplexExpression() {
        BigDecimal result = Main.evaluate("((1+2)*3-4)/5");
        assertEquals(new BigDecimal("1.0000000000"), result);
        List<String> history = Main.getHistory();
        assertEquals(6, history.size());
        assertEquals("((1+2)*3-4)/5 = 1.0000000000", history.get(5));
    }
}