import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    @BeforeEach
    public void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*(4"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*)4"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3a4"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertEquals("-2+3 = 1", history.get(0));

        result = Main.evaluate("2+-3");
        assertEquals(new BigDecimal("-1"), result);
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+-3 = -1", history.get(1));
    }

    @Test
    public void testMultipleEvaluations() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4*5 = 20", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testMainBootstrap() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }
}