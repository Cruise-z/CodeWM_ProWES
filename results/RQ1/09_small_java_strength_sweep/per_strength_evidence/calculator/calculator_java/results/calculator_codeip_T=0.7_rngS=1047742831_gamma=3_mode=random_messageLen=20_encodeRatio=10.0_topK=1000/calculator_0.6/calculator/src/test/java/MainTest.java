import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // Ensure no exceptions are thrown and main returns quickly
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+*5"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+(5"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+5)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+5+"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+5-"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+5*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+5/"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+5."));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10+5a"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations should be recorded
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testMultipleEvaluations() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        Main.evaluate("10/3");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("10/3 = 3.3333333333", history.get(2));
    }
}