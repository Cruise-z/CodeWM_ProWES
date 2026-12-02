import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        // Call main to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
        // No assertions needed here as main is expected to run without exceptions
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero."));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+*2");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertTrue(exception.getMessage().contains("Insufficient operands"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("((1+2)");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+2)");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Only successful evaluations are recorded
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}