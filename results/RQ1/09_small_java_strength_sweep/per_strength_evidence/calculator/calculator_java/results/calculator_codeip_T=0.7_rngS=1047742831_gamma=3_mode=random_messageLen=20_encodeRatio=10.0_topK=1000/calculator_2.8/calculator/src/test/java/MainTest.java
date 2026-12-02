import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test checks that Main.main can be called without throwing exceptions.
        // Since the method is deterministic and does not perform I/O, we assert nothing specific here.
        assertTrue(true, "Main.main should execute without exceptions.");
    }

    @Test
    void testOperatorPrecedence() throws IllegalArgumentException {
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(new BigDecimal("14"), result, "Expected result for '2 + 3 * 4' should be '14'.");

        List<String> history = Main.getHistory();
        assertEquals("2 + 3 * 4 = 14", history.get(history.size() - 1), "History should contain '2 + 3 * 4 = 14'.");
    }

    @Test
    void testParenthesesAndDecimals() throws IllegalArgumentException {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(new BigDecimal("22.5"), result, "Expected result for '(2 + 3) * 4.5' should be '22.5'.");

        List<String> history = Main.getHistory();
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(history.size() - 1), "History should contain '(2 + 3) * 4.5 = 22.5'.");
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Test division by zero error
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5 / 0");
        }, "Division by zero should throw IllegalArgumentException.");

        // Test invalid character error
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5 $ 3");
        }, "Invalid character should throw IllegalArgumentException.");

        // Check history only contains successful evaluations
        Main.clearHistory();
        try {
            Main.evaluate("5 + 3");
            Main.evaluate("5 / 0"); // Should not be added to history
            Main.evaluate("10 - 2");
        } catch (IllegalArgumentException ignored) {}

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain exactly two successful evaluations.");
        assertEquals("5 + 3 = 8", history.get(0), "First history entry should be '5 + 3 = 8'.");
        assertEquals("10 - 2 = 8", history.get(1), "Second history entry should be '10 - 2 = 8'.");
    }
}