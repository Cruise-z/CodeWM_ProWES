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
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++5");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+5");
        });
        assertEquals("Mismatched parentheses at position 4", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only record successful evaluations
    }

    @Test
    void testHistoryRecording() {
        Main.evaluate("3+5");
        Main.evaluate("3-5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3+5 = 8", history.get(0));
        assertEquals("3-5 = -2", history.get(1));
    }
}