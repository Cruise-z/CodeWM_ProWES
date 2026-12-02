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
        // Testing basic operator precedence
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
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
        
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        // Testing error handling and ensuring only successful evaluations are recorded in history
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero.", exception.getMessage());

        // Testing invalid expression
        Exception invalidExpressionException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10+*2");
        });
        assertTrue(invalidExpressionException.getMessage().contains("Invalid character"));

        // Testing mismatched parentheses
        Exception mismatchedException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(10+5");
        });
        assertEquals("Mismatched parentheses.", mismatchedException.getMessage());

        // History should not include the failed evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are recorded
    }
}