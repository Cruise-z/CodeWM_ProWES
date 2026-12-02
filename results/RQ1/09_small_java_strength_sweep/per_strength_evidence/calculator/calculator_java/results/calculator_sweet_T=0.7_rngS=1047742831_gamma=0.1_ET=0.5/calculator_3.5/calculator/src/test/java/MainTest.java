import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluateUnaryMinus() {
        BigDecimal result = Main.evaluate("3-(-2)");
        assertEquals(new BigDecimal("5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3-(-2) = 5", history.get(0));
    }

    @Test
    void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(1-3)");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }

    @Test
    void testEvaluateMalformedExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++4");
        });
        assertTrue(exception.getMessage().contains("Unknown symbol '+' at position 1"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }

    @Test
    void testClearHistory() {
        Main.evaluate("2+3");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testGetHistoryMultipleEvaluations() {
        Main.evaluate("2+3");
        Main.evaluate("3*4");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("3*4 = 12", history.get(1));
    }
}