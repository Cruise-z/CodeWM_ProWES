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
            Main.evaluate("abc");
        });
        assertTrue(exception.getMessage().startsWith("Malformed number at position"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertEquals("Unexpected token type in RPN", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Previous successful evaluations should remain
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(new BigDecimal("-2"), result);

        result = Main.evaluate("3--2");
        assertEquals(new BigDecimal("5"), result);

        List<String> history = Main.getHistory();
        assertEquals(4, history.size());
        assertEquals("-5+3 = -2", history.get(2));
        assertEquals("3--2 = 5", history.get(3));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+2");
        Main.evaluate("3*3");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}