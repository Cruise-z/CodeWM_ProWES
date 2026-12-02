import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // No assertion needed as main() should start and return without side effects
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3)");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+a");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+.");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate(".2+");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*");
        });

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should only contain successful evaluations");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("-1");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("-1 = -1", history.get(2));
    }

    @Test
    public void testClearHistory() {
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should be cleared");
    }
}