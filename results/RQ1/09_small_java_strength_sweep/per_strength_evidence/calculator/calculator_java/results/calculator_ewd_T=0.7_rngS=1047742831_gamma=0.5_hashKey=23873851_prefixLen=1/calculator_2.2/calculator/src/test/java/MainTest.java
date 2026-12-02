import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() starts and returns without errors.
        Main.main(new String[]{});
        // Since the method doesn't produce any output or side effects, this is a simple call.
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
            Main.evaluate("1/0");
        });
        assertNotNull(exception);
        assertEquals("Division by zero", exception.getMessage());

        List<String> historyBefore = Main.getHistory();
        int historySizeBefore = historyBefore.size();

        Exception malformedNumberException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("abc");
        });
        assertNotNull(malformedNumberException);
        assertEquals("Malformed number at position 0", malformedNumberException.getMessage());

        List<String> historyAfter = Main.getHistory();
        int historySizeAfter = historyAfter.size();
        assertEquals(historySizeBefore, historySizeAfter, "History should not record failed evaluations");

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertTrue(clearedHistory.isEmpty(), "History should be cleared after clearHistory()");
    }
}