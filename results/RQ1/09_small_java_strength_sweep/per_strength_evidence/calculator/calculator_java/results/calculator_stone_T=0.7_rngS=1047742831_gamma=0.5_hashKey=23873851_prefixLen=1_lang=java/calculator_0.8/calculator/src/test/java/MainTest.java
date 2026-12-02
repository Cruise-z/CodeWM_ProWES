import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+");
        });
        assertTrue(exception.getMessage().startsWith("Unexpected token at position"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5*(2+");
        });
        assertEquals("Mismatched parentheses at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5*(2+)");
        });
        assertEquals("Mismatched parentheses at position 3", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No new entries added due to errors
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+3");
        Main.evaluate("10-2");
        List<String> history = Main.getHistory();
        assertEquals(4, history.size());

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}