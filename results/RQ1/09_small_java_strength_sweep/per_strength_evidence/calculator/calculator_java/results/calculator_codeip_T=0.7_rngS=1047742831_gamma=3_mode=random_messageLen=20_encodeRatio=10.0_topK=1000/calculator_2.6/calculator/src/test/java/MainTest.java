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
        assertEquals(new BigDecimal("14"), result, "Operator precedence error in evaluation.");

        // Check history record
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "Expected one history record.");
        assertEquals("2 + 3 * 4 = 14", history.get(0), "Incorrect history record.");
    }

    @Test
    void testParenthesesAndDecimals() throws IllegalArgumentException {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(new BigDecimal("22.5"), result, "Parentheses and decimal evaluation error.");

        // Check history record
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "Expected two history records.");
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(1), "Incorrect history record.");
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Division by zero should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10 / 0");
        }, "Expected division by zero error not thrown.");

        // Check history record - should only contain successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "Expected only successful evaluations in history.");
        assertDoesNotContain(history, "10 / 0 =", "Failed expression should not be in history.");
    }

    private void assertDoesNotContain(List<String> list, String value, String message) {
        for (String item : list) {
            if (item.startsWith(value)) {
                fail(message);
            }
        }
    }
}