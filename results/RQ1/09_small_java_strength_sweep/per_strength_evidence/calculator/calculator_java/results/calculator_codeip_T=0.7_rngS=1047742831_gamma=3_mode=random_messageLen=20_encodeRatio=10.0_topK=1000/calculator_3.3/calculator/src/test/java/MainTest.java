
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test checks that Main.main can start and finish without exceptions.
        // Since the method is deterministic and does not perform I/O, we assert nothing specific here.
        assertTrue(true, "Main.main should execute without throwing an exception.");
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result, "Expected result of '2+3*4' is 14");

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1), "History should record '2+3*4 = 14'");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result, "Expected result of '(2+3)*4.5' is 22.5");

        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1), "History should record '(2+3)*4.5 = 22.5'");
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Test division by zero error
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        }, "Evaluating '1/0' should throw IllegalArgumentException due to division by zero.");

        // Ensure division by zero error does not add to history
        List<String> historyBefore = new ArrayList<>(Main.getHistory());

        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        }, "Evaluating '1/0' should still throw IllegalArgumentException due to division by zero.");

        List<String> historyAfter = new ArrayList<>(Main.getHistory());

        assertEquals(historyBefore, historyAfter, "History should remain unchanged after attempting to evaluate '1/0'");
    }

    @Test
    void testClearHistory() {
        Main.evaluate("5+5");
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after calling clearHistory()");
    }
}