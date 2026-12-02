import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testDivisionByZeroError() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero."));
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should not include the failed expression
    }

    @Test
    void testClearHistory() {
        Main.evaluate("10+5");
        assertEquals(3, Main.getHistory().size());
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}