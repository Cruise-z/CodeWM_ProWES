import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory();
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testEvaluateMalformedExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-3-3-");
        });
        assertEquals("Malformed expression", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testEvaluateMultipleExpressions() {
        Main.evaluate("3-(-1)");
        Main.evaluate("3-3-3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3-(-1) = 4", history.get(0));
        assertEquals("3-3-3 = -3", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("3-(-1)");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testMalformedNumber() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-3-3-abc");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}