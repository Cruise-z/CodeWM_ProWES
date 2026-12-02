import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions
        Main.main(new String[]{});
        // No assertions needed for this test since main() should just return without any I/O
    }

    @Test
    void testOperatorPrecedence() {
        // Testing simple expression with operator precedence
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
        // Testing expression with parentheses and decimals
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
        assertEquals("Division by zero", exception.getMessage());

        // Testing malformed expression error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertTrue(exception.getMessage().contains("Insufficient operands for operator: +"));

        // Testing invalid character error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        // Testing mismatched parentheses error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // History should only contain successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only previous successful evaluations are stored
    }
}