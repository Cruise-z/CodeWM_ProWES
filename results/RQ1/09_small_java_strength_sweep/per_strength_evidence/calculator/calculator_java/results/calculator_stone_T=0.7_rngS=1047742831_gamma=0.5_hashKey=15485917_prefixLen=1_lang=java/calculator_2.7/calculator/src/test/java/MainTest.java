import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @Test
    public void testBasicEvaluation() {
        // Test basic operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        // Test handling of parentheses and decimals
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandling() {
        // Test division by zero
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+abc");
        });
        assertTrue(exception.getMessage().contains("Invalid number"));

        // Test unexpected character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+");
        });
        assertTrue(exception.getMessage().contains("Unexpected character"));

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));
    }

    @Test
    public void testHistoryAfterErrors() {
        // Test history does not record failed evaluations
        try {
            Main.evaluate("5/0"); // Division by zero
        } catch (IllegalArgumentException ignored) {
            // Ignore expected exception
        }

        try {
            Main.evaluate("2+abc"); // Malformed number
        } catch (IllegalArgumentException ignored) {
            // Ignore expected exception
        }

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations recorded

        // Test successful evaluation records history
        Main.evaluate("3+4");
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3+4 = 7", history.get(0));
    }

    @Test
    public void testDeterministicDemo() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("5-3/2 = 3.5", history.get(2));
    }
}