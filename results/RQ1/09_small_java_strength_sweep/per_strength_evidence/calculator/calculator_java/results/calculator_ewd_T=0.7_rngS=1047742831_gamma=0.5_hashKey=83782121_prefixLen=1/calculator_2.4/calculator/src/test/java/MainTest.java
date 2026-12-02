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
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1+*3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(1+3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1+3)"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "Only valid expressions should be recorded in history");

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History should be cleared");
    }
}