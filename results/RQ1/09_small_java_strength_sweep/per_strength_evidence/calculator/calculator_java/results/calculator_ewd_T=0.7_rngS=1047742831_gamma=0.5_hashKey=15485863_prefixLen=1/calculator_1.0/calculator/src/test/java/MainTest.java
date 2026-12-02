import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    public void testEvaluateErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"));
        assertEquals(0, history.size());

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3*4"));
        assertEquals(0, history.size());
    }

    @Test
    public void testEvaluateUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2+3 = 1", history.get(0));

        result = Main.evaluate("2--3");
        assertEquals(new BigDecimal("5"), result);
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2--3 = 5", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        assertEquals(2, Main.getHistory().size());
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}