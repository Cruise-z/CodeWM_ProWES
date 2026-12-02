import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions and returns quickly.
        Main.main(new String[]{});
        // No assertion needed for this test since it checks for normal execution.
    }

    @Test
    void testOperatorPrecedence() {
        // Testing the basic operator precedence rule.
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Checking history after evaluation
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing parentheses and decimal handling.
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Checking history after evaluation
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        // Testing error reporting for division by zero.
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Testing history to ensure only successful evaluations are recorded.
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should remain unchanged after the error.

        // Testing error reporting for invalid characters.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        // Testing error reporting for malformed numbers.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });
        assertTrue(exception.getMessage().contains("Malformed number"));

        // Testing error reporting for mismatched parentheses.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        assertFalse(exception.getMessage().contains("Mismatched parentheses"), "Mismatched parentheses should not be thrown here");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // History should remain unchanged after all errors.
        history = Main.getHistory();
        assertEquals(2, history.size());

        // Clearing history and checking if it's empty.
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}