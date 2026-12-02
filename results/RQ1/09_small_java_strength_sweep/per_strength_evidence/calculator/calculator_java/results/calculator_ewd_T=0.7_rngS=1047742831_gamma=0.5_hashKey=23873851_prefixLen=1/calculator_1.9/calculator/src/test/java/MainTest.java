import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*");
        });
        assertEquals("Unexpected token at position 2", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        // No failed evaluations should be recorded in history
        assertEquals(2, history.size());
    }

    @Test
    void testClearHistory() {
        Main.evaluate("5+5");
        Main.evaluate("10-2");
        List<String> history = Main.getHistory();
        assertEquals(4, history.size()); // Previous tests added entries

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());

        Main.evaluate("3*3");
        history = Main.getHistory();
        assertEquals("3*3 = 9", history.get(0));
    }

    @Test
    void testDeterministicDemo() {
        // This test ensures the deterministic demo in main() executes without errors
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }
}