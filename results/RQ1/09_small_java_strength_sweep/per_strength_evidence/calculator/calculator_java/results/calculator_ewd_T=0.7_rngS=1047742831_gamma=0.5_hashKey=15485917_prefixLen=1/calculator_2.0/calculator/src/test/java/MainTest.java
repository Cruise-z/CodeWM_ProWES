import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main runs without errors and does not perform I/O or side effects
        // that break determinism.
    }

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
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3)");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are added to history
    }
}