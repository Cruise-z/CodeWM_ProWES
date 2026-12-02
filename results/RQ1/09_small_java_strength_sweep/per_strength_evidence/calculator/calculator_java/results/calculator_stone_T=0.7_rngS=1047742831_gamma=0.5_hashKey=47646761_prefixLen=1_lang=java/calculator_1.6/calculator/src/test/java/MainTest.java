import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw exceptions and runs as expected.
        assertDoesNotThrow(() -> Main.main(new String[0]));
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("10/3 = 3.3333333333", history.get(2));
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    public void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.stream().filter(s -> s.contains("10/0")).count());
    }

    @Test
    public void testGetHistory() {
        Main.clearHistory();
        Main.evaluate("5+5");
        Main.evaluate("10-2");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10-2 = 8", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.clearHistory();
        Main.evaluate("1+1");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}