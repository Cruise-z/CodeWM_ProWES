import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions and returns quickly.
        Main.main(new String[]{});
        // No assertion needed for this test since it checks for runtime success and quick return.
    }

    @Test
    void testOperatorPrecedence() {
        // Testing basic operator precedence
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Checking history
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
        
        // Checking history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Testing division by zero error
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero.", exception.getMessage());

        // Testing invalid character error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10@5");
        });
        assertEquals("Invalid character '@' at position 2.", exception.getMessage());

        // Testing malformed number error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10..5");
        });
        assertEquals("Invalid number format at position 2.", exception.getMessage());

        // Testing mismatched parentheses error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(10+5");
        });
        assertEquals("Mismatched parentheses.", exception.getMessage());

        // Testing history after errors (only successful evaluations are recorded)
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only the previous successful evaluations are stored
    }
}