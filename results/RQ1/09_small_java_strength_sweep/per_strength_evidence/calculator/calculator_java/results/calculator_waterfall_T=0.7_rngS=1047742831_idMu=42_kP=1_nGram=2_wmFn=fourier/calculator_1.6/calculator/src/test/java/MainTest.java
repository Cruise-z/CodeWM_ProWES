import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() runs without throwing exceptions and does not perform I/O.
        Main.main(new String[]{});
    }

    @Test
    void testOperatorPrecedence() {
        // Test operator precedence: evaluate("2+3*4") should return BigDecimal 14.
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
        // Test parentheses and decimals: evaluate("(2+3)*4.5") should return BigDecimal 22.5.
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        // Test error reporting for division by zero.
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero.", exception.getMessage());
        
        // Verify history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should not include failed evaluations
        
        // Clear history and verify
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}