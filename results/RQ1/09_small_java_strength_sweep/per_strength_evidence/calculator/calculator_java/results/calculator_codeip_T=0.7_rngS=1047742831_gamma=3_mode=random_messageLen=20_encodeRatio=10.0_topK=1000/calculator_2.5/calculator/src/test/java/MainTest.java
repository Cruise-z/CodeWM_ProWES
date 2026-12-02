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

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry after one evaluation.");
        assertEquals("2 + 3 * 4 = 14", history.get(0), "History entry should match the expression and result.");
    }

    @Test
    void testParenthesesAndDecimals() throws IllegalArgumentException {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(new BigDecimal("22.5"), result, "Parentheses and decimals handling error in evaluation.");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry after one evaluation.");
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(0), "History entry should match the expression and result.");
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Division by zero test
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10 / 0");
        });
        assertEquals("Division by zero error", exception.getMessage(), "Incorrect error message for division by zero.");

        // Mismatched parentheses test
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2 + 3 * 4");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"), "Incorrect error message for mismatched parentheses.");

        // Invalid character test
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2 + 3 * 4 # 5");
        });
        assertTrue(exception.getMessage().contains("Invalid character"), "Incorrect error message for invalid character.");

        // Ensure history only contains successful evaluations
        Main.clearHistory();
        Main.evaluate("10 / 2");
        history = Main.getHistory();
        assertEquals(1, history.size(), "History should only contain the successful evaluation.");
        assertEquals("10 / 2 = 5", history.get(0), "History entry should match the expression and result.");
    }
}