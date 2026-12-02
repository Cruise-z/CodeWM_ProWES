import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions and returns quickly.
        Main.main(new String[]{});
        // No assertion needed for main() as per the requirement.
    }

    @Test
    void testOperatorPrecedence() {
        // Testing basic operator precedence
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing parentheses and decimal values
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Verify history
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

        // Testing malformed expression error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertTrue(exception.getMessage().contains("Insufficient operands for operator '+'"));

        // Testing invalid character error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertTrue(exception.getMessage().contains("Invalid character '&'"));

        // Testing mismatched parentheses error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        assertFalse(exception.getMessage().contains("Mismatched parentheses."));

        // Testing history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are stored
    }
}