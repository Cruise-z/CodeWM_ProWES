import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory();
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
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5+a"));
        assertEquals(0, history.size());

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(5+3"));
        assertEquals(0, history.size());

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5+3)"));
        assertEquals(0, history.size());

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5++3"));
        assertEquals(0, history.size());

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5-"));
        assertEquals(0, history.size());
    }

    @Test
    void testHistoryRecording() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        Main.evaluate("5-3/2");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("5-3/2 = 3.5", history.get(2));

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}