import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main starts and returns without I/O or side effects
        // Since the demo in main() does not perform any I/O, this is a simple pass-through test
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(0));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3/");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3*");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+abc");
        });
        assertTrue(exception.getMessage().contains("Unexpected character"));
    }

    @Test
    public void testHistoryBehavior() {
        Main.clearHistory();
        Main.evaluate("2+2");
        Main.evaluate("3*3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+2 = 4", history.get(0));
        assertEquals("3*3 = 9", history.get(1));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}