import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        Main.clearHistory();
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
        Main.clearHistory();
    }

    @Test
    void testErrorReporting() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+");
        });
        assertEquals("Unexpected number of items on stack after RPN evaluation", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("a");
        });
        assertEquals("Invalid character at position 0: a", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations recorded
    }

    @Test
    void testHistoryRecording() {
        Main.evaluate("10-2");
        Main.evaluate("3*7");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("10-2 = 8", history.get(0));
        assertEquals("3*7 = 21", history.get(1));
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size()); // History cleared
    }
}