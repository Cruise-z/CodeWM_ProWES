import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expectedResult = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expectedResult = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+(3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+)3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2*a"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2++3"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No new entries added due to errors
    }

    @Test
    public void testHistoryManagement() {
        Main.clearHistory();
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4*5 = 20", history.get(1));

        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}