import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainStartup() {
        // Call the main method to ensure it starts and returns without side effects
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test simple operation involving addition and multiplication
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigInteger.valueOf(14), result.toBigInteger());
        
        // Verify history was recorded correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression containing parentheses and decimal
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        
        // Verify history was recorded correctly
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorHandling() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));
        
        // Verify no erroneous calculation was logged into history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-abc/2");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid number: abc"));

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Mismatched parentheses: no matching close parenthesis"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3)");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Mismatched parentheses: no matching open parenthesis"));
    }

    @Test
    void testClearHistory() {
        // Verify initial empty history
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Execute a sample evaluation
        Main.evaluate("3-2/2");

        // Verify single entry history
        history = Main.getHistory();
        assertEquals(1, history.size());

        // Clear history then recheck
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}