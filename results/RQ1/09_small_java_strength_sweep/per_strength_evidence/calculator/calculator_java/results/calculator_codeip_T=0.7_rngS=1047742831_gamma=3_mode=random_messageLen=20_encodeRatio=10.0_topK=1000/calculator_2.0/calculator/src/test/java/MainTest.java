import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        // Call Main.main to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
        // This test does not assert anything because the main method is deterministic and should not throw exceptions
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
    public void testErrorHandlingAndHistory() {
        // Division by zero should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Ensure that only successful evaluations are recorded in history
        Main.clearHistory();
        Main.evaluate("5+5");
        Main.evaluate("10/0"); // This should not add to history due to exception
        Main.evaluate("3*3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("3*3 = 9", history.get(1));

        // Clear history and verify it's empty
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}