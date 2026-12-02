import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @Test
    public void testBasicEvaluation() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No history should be recorded for failed evaluations
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5+3 = -2", history.get(0));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testMultipleExpressions() {
        Main.evaluate("3+3");
        Main.evaluate("4*4");
        Main.evaluate("5-5");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("3+3 = 6", history.get(0));
        assertEquals("4*4 = 16", history.get(1));
        assertEquals("5-5 = 0", history.get(2));
    }
}