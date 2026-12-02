import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testEvaluatePrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("1/0")
        );
        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No new entry added due to error
    }

    @Test
    public void testHistoryClearing() {
        Main.clearHistory();

        Main.evaluate("5-3/2");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("5-3/2 = 3.5", history.get(0));

        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}