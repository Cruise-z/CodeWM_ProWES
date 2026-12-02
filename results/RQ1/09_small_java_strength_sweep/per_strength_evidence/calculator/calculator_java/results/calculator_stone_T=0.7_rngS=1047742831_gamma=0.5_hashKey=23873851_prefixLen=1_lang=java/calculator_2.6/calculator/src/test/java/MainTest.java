import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No new entry for the failed evaluation
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");

        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() executes without errors
        Main.main(new String[]{});
        // No assertions needed as main() is deterministic and has no side effects
    }
}