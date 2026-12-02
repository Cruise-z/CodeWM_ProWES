import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testEvaluateWithOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateWithParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateWithErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No new entry added due to error
    }

    @Test
    public void testHistoryManagement() {
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());

        Main.evaluate("10+20");
        Main.evaluate("30/3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("10+20 = 30", history.get(0));
        assertEquals("30/3 = 10", history.get(1));

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}