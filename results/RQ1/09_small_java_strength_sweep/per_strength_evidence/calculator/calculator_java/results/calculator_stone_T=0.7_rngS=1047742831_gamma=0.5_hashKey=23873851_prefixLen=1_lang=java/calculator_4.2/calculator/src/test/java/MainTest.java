import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });

        // Check history (no record of failed evaluation)
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No change in size
    }

    @Test
    void testClearHistory() {
        Main.evaluate("1+2"); // Add an entry to history
        List<String> initialHistory = Main.getHistory();
        assertEquals(3, initialHistory.size());

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertEquals(0, clearedHistory.size()); // History should be empty
    }
}