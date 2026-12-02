import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14").stripTrailingZeros(), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5").stripTrailingZeros(), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3*4.5"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5.6"));

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("7-3/0"));

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
    }

    @Test
    void testHistoryRecording() {
        BigDecimal result1 = Main.evaluate("2+3*4");
        BigDecimal result2 = Main.evaluate("(2+3)*4.5");

        assertEquals(new BigDecimal("14").stripTrailingZeros(), result1);
        assertEquals(new BigDecimal("22.5").stripTrailingZeros(), result2);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }
}