import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Test simple expression with operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Test expression with parentheses and decimals
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Ensure no history is added for failed evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3&4");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character '&"));
        // Ensure no history is added for failed evaluations
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertTrue(exception.getMessage().startsWith("Mismatched parentheses"));
        // Ensure no history is added for failed evaluations
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test malformed number
        exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate("2+3a4");
        });
        // Ensure no history is added for failed evaluations
        history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testHistoryRecording() {
        // Test multiple successful evaluations and history recording
        Main.evaluate("5+5");
        Main.evaluate("10-3");
        Main.evaluate("2*8");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10-3 = 7", history.get(1));
        assertEquals("2*8 = 16", history.get(2));

        // Clear history and verify it's empty
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}