import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    public void testEvaluate_OperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testEvaluate_DivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0"), "History should not contain failed evaluations");
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearing");
    }
}