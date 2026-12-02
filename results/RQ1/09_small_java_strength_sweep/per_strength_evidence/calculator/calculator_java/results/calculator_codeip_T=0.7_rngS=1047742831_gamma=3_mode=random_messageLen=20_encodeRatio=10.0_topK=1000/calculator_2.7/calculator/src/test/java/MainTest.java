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
        try {
            Main.evaluate("10 / 0");
            fail("Division by zero should throw IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            assertEquals("Division by zero error", e.getMessage(), "Expected message for division by zero error.");
        }

        // Check history to ensure only successful evaluations are recorded.
        List<String> history = Main.getHistory();
        for (String record : history) {
            assertFalse(record.contains("/ 0"), "History should not contain failed evaluations like '10 / 0'.");
        }
    }
}