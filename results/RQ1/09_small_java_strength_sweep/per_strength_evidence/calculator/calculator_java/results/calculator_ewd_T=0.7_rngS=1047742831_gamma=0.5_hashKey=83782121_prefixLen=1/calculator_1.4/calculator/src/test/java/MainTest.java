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
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*5)");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(a)+3");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*(4+5");
        });

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should only contain successful evaluations");
    }

    @Test
    void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");
        assertEquals(4, Main.getHistory().size());

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History should be cleared");
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-3+4");
        assertEquals(BigDecimal.valueOf(1), result);
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("-3+4 = 1", history.get(2));

        result = Main.evaluate("5--6");
        assertEquals(BigDecimal.valueOf(11), result);
        history = Main.getHistory();
        assertEquals(4, history.size());
        assertEquals("5--6 = 11", history.get(3));

        result = Main.evaluate("-(2+3)");
        assertEquals(BigDecimal.valueOf(-5), result);
        history = Main.getHistory();
        assertEquals(5, history.size());
        assertEquals("-(2+3) = -5", history.get(4));
    }
}