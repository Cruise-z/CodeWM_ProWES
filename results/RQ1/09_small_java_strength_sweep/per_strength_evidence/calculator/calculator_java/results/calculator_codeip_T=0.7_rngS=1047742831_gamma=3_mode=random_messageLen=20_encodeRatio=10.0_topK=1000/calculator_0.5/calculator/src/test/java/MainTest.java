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
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero."));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+*2");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertTrue(exception.getMessage().contains("Insufficient operands"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("((1+2)");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        // Check history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertFalse(history.contains("10/0"));
        assertFalse(history.contains("1+*2"));
        assertFalse(history.contains("1+"));
        assertFalse(history.contains("((1+2)"));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        Main.evaluate("10-2");
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}