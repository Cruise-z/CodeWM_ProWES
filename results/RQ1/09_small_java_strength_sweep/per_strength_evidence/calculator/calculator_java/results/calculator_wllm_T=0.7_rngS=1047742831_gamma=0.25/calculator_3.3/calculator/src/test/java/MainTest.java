
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testMainDemo() {
        // Call the main method and ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test expression with correct operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression with parentheses and decimal values
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+a");
        });
        assertEquals("Invalid character 'a' at position 1", exception.getMessage());

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Verify no history was added for errors
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testClearHistory() {
        // Evaluate an expression to populate history
        Main.evaluate("3+4");
        // Clear history
        Main.clearHistory();
        // Verify history is empty
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}