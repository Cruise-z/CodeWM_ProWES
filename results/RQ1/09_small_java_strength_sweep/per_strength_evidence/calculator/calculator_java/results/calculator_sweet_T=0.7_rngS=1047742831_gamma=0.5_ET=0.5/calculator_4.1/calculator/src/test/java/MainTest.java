import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Test division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"));
        assertEquals(0, history.size());

        // Test malformed number
        assertThrows(NumberFormatException.class, () -> Main.evaluate("2++3"));
        assertEquals(0, history.size());

        // Test mismatched parentheses
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3"));
        assertEquals(0, history.size());

        // Test empty expression
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(""));
        assertEquals(0, history.size());
    }

    @Test
    void testHistoryRecording() {
        Main.evaluate("5+5");
        Main.evaluate("10+10");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10+10 = 20", history.get(1));

        // Clear history
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}