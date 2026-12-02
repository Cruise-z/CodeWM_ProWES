import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMainStartup() {
        // Call the main method to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
    }

    @Test
    void testOperatorPrecedence() {
        // Test expression "2+3*4"
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Test expression "(2+3)*4.5"
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        
        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3$4");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character"));
        
        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3..4");
        });
        assertTrue(exception.getMessage().startsWith("Invalid number"));
        
        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Check history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
    }

    @Test
    void testClearHistory() {
        // Evaluate an expression
        Main.evaluate("1+1");
        // Check history size before clearing
        assertEquals(1, Main.getHistory().size());
        // Clear history
        Main.clearHistory();
        // Check history size after clearing
        assertEquals(0, Main.getHistory().size());
    }
}