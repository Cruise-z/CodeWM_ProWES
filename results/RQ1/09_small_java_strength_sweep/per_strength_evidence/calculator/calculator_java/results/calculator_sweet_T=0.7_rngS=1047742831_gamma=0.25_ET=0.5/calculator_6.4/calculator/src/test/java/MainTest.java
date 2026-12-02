import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainMethodDeterministicDemo() {
        // Call the main method and ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testEvaluateDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        List<String> history = Main.getHistory();
        // History should only contain successful evaluations
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("3+3");
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}