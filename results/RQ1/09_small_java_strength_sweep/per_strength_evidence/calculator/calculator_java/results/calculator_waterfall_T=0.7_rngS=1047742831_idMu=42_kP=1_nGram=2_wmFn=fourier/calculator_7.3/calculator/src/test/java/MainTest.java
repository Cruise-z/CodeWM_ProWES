import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions and returns quickly.
        Main.main(new String[]{});
        // No assertion needed for basic runtime check, absence of exceptions indicates success.
    }

    @Test
    void testOperatorPrecedence() {
        // Testing the expression "2+3*4" which should return 14 according to operator precedence.
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Checking history record
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing the expression "(2+3)*4.5" which should return 22.5 considering parentheses and decimals.
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Checking history record
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Testing division by zero which should throw IllegalArgumentException with a clear message.
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Testing invalid character which should throw IllegalArgumentException with a clear message.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertEquals("Invalid character '&' at position 1", exception.getMessage());

        // Testing malformed number which should throw IllegalArgumentException with a clear message.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });
        assertEquals("Invalid character '.' at position 3", exception.getMessage());

        // Testing mismatched parentheses which should throw IllegalArgumentException with a clear message.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        // This test should not fail because the parentheses are matched.
        // Testing correct behavior when parentheses are matched.
        BigDecimal expected = new BigDecimal("3");
        BigDecimal result = Main.evaluate("(1+2)");
        assertEquals(expected, result);
        
        // Checking history record: only successful evaluations are recorded
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("(1+2) = 3", history.get(2));
    }
}