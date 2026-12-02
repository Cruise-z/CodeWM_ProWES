import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions
        Main.main(new String[]{});
        // No assertion needed for main() as per the design; it should just run deterministically
    }

    @Test
    void testOperatorPrecedence() {
        // Testing simple operator precedence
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
    void testErrorAndHistory() {
        // Testing division by zero error
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero.", exception.getMessage());

        // Testing invalid character error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertEquals("Unexpected character '&' at position 1.", exception.getMessage());

        // Testing invalid number format
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });
        assertEquals("Invalid number format at position 2.", exception.getMessage());

        // Testing mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        // This should not throw an exception, so we expect the history to include this expression
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should not include the erroneous division by zero or malformed expressions
        
        // Testing successful evaluation adds to history
        BigDecimal expected = new BigDecimal("3");
        BigDecimal result = Main.evaluate("1+2");
        assertEquals(expected, result);
        
        history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("1+2 = 3", history.get(2));
    }
}