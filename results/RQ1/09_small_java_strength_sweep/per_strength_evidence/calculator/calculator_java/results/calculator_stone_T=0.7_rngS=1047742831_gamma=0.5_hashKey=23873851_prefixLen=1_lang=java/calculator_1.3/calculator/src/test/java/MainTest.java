import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() starts and returns without errors
        Main.main(new String[]{});
        // Since the method is deterministic and has no side effects, we just call it
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5++3");
        });
        assertTrue(exception.getMessage().contains("Invalid operator"));

        List<String> history = Main.getHistory();
        assertFalse(history.contains("10/0"));
        assertFalse(history.contains("5++3"));

        // Clear history to ensure no side effects between tests
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(new BigDecimal("-2"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("-5+3 = -2"));

        result = Main.evaluate("3--2");
        assertEquals(new BigDecimal("5"), result);
        history = Main.getHistory();
        assertTrue(history.contains("3--2 = 5"));
    }
}