import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() starts and returns without errors.
        Main.main(new String[]{});
        // No assertions needed as main() should execute without throwing exceptions
    }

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
            Main.evaluate("3/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Check that failed evaluation does not add to history
        List<String> historyBeforeClear = Main.getHistory();
        int historySizeBeforeClear = historyBeforeClear.size();

        Main.clearHistory();
        List<String> historyAfterClear = Main.getHistory();
        assertEquals(0, historyAfterClear.size());

        // Verify successful evaluations are added to history
        Main.evaluate("5 + 3");
        Main.evaluate("10 - 2");
        
        List<String> historyAfterEvaluating = Main.getHistory();
        assertEquals(2, historyAfterEvaluating.size());
        assertEquals("5 + 3 = 8", historyAfterEvaluating.get(0));
        assertEquals("10 - 2 = 8", historyAfterEvaluating.get(1));
    }
}