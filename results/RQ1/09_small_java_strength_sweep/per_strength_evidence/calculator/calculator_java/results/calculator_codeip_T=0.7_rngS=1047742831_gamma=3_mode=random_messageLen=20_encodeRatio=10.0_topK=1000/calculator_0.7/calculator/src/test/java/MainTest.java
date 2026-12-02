import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        // Call main to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
        // No assertion needed here as long as main completes without exceptions
    }

    @Test
    public void testOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        try {
            Main.evaluate("10/0");
            fail("Expected IllegalArgumentException for division by zero");
        } catch (IllegalArgumentException e) {
            assertEquals("Division by zero", e.getMessage());
        }
        try {
            Main.evaluate("1+2*");
            fail("Expected IllegalArgumentException for invalid expression");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().startsWith("Invalid character"));
        }
        try {
            Main.evaluate("(1+2");
            fail("Expected IllegalArgumentException for mismatched parentheses");
        } catch (IllegalArgumentException e) {
            assertEquals("Mismatched parentheses", e.getMessage());
        }
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are recorded
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}