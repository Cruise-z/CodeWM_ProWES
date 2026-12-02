import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        // Call main to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
    }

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
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("invalid");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only valid expressions are recorded
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");
        List<String> history = Main.getHistory();
        assertEquals(4, history.size());

        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}