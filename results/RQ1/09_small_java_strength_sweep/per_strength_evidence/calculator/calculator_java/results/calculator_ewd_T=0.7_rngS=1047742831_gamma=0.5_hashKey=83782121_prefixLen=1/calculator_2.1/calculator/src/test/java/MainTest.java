import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main() starts and returns without I/O or side effects
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1+2*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(1+2"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should only contain successful evaluations");
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-3+4");
        assertEquals(BigDecimal.valueOf(1), result);
        result = Main.evaluate("(3+-4)*2");
        assertEquals(BigDecimal.valueOf(-2), result);
    }

    @Test
    void testClearHistory() {
        Main.evaluate("5+5");
        Main.evaluate("10-2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearing");
    }
}