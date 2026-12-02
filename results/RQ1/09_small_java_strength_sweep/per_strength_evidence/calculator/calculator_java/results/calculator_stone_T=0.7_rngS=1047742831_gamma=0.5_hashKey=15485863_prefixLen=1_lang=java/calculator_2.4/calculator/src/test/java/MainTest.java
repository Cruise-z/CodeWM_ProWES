import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testEvaluate_OperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3 = 5", history.get(0)); // This assumes intermediate steps are logged
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testEvaluate_ErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+(3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5."));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*4)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*4a"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations should be recorded
    }

    @Test
    void testEvaluate_UnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertEquals("-2+3 = 1", history.get(0));

        result = Main.evaluate("2+-3");
        assertEquals(new BigDecimal("-1"), result);
        assertEquals("-2+3 = 1", history.get(0));
        assertEquals("2+-3 = -1", history.get(1));

        result = Main.evaluate("2+3*(-1)");
        assertEquals(new BigDecimal("-1"), result);
        assertEquals("-2+3 = 1", history.get(0));
        assertEquals("2+-3 = -1", history.get(1));
        assertEquals("2+3*(-1) = -1", history.get(2));

        result = Main.evaluate("2+3*(4-1)");
        assertEquals(new BigDecimal("11"), result);
        assertEquals("-2+3 = 1", history.get(0));
        assertEquals("2+-3 = -1", history.get(1));
        assertEquals("2+3*(-1) = -1", history.get(2));
        assertEquals("2+3*(4-1) = 11", history.get(3));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("2+3*4");
        assertEquals(1, Main.getHistory().size());
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}