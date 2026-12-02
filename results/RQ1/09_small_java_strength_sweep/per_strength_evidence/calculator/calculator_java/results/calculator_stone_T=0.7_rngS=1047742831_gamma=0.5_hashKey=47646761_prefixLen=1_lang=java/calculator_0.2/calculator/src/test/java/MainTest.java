import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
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
        assertEquals("Division by zero.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations should be recorded
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testDeterministicDemo() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("10/3 = 3.3333333333", history.get(2));
    }
}