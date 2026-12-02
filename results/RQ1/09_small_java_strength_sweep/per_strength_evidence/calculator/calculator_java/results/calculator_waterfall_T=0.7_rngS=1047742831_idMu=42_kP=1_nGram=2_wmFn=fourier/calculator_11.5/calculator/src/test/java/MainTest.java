import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions and exits cleanly.
        Main.main(new String[]{});
        // No assertion needed for main() as per the requirement to return quickly without I/O.
    }

    @Test
    void testOperatorPrecedence() {
        // Testing basic operator precedence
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
    void testErrorHandlingAndHistory() {
        // Testing division by zero error
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero.", exception.getMessage());

        // Testing invalid character error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertEquals("Invalid character '&' at position 1.", exception.getMessage());

        // Testing malformed number error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });
        assertEquals("Invalid character '.' at position 3.", exception.getMessage());

        // Testing mismatched parentheses error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        assertEquals("Mismatched parentheses.", exception.getMessage());

        // History should not record failed evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are recorded
    }
}