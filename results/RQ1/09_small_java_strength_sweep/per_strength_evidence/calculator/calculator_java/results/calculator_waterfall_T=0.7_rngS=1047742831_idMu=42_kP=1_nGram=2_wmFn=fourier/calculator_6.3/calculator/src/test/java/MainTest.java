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
        // Testing the basic operator precedence rule: multiplication before addition.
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
        // Testing parentheses and decimals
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
        // Testing division by zero error
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Testing malformed number error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.+");
        });
        assertEquals("Malformed number at end of expression", exception.getMessage());

        // Testing invalid character error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertEquals("Invalid character '&' at position 1", exception.getMessage());

        // Testing mismatched parentheses error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        // This should not throw an exception, so we expect the history to contain the last successful evaluation
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should not include the failed evaluations

        // Testing unary minus handling (not supported)
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-2+3");
        });
        assertEquals("Unary minus is not supported at position 0", exception.getMessage());

        // Clearing history
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}