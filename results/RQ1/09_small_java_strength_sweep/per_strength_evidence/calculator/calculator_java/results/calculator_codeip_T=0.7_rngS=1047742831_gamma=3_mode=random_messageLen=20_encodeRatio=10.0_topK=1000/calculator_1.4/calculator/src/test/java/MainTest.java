import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clear before each test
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
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // Ensure no history entry for failed evaluation
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+2");
        Main.evaluate("3*4");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testGetHistoryWithMultipleEvaluations() {
        Main.evaluate("5+5");
        Main.evaluate("10*10");
        Main.evaluate("100/10");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10*10 = 100", history.get(1));
        assertEquals("100/10 = 10", history.get(2));
    }
}