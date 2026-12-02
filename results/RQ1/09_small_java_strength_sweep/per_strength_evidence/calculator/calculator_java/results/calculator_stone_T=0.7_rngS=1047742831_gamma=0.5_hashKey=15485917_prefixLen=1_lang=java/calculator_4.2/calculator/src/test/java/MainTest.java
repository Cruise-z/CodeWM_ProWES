import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensures history is clean before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Cleans up history after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertTrue(history.contains("3-(-2) = 5"));
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorReportingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3/0")
        );
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertFalse(history.contains("3/0 = 0")); // Division should not add to history
    }

    @Test
    public void testHistoryOnlySuccessfulEvaluations() {
        try {
            Main.evaluate("3/0"); // This should fail
        } catch (IllegalArgumentException ignored) {
            // Expected
        }
        Main.evaluate("3+2"); // This should succeed
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertFalse(history.contains("3/0")); // Only successful evaluations in history
        assertTrue(history.contains("3+2 = 5"));
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-1+2");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("-1+2 = 1"));
    }

    @Test
    public void testComplexExpression() {
        BigDecimal result = Main.evaluate("3 + 4 * 2 / (1 - 5)");
        assertEquals(new BigDecimal("-1.75"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("3 + 4 * 2 / (1 - 5) = -1.75"));
    }

    @Test
    public void testUnaryMinusWithParentheses() {
        BigDecimal result = Main.evaluate("-(3-5)");
        assertEquals(new BigDecimal("2"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains(-(3-5) = 2"));
    }

    @Test
    public void testDecimalNumbers() {
        BigDecimal result = Main.evaluate("3.5 * 2.5");
        assertEquals(new BigDecimal("8.75"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("3.5 * 2.5 = 8.75"));
    }

    @Test
    public void testMultipleParentheses() {
        BigDecimal result = Main.evaluate("((3 + 4) * 2) / (1 - 5)");
        assertEquals(new BigDecimal("-1.75"), result);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("((3 + 4) * 2) / (1 - 5) = -1.75"));
    }

    @Test
    public void testEmptyHistoryAfterClearHistory() {
        Main.evaluate("3 + 4");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertTrue(history.isEmpty());
    }
}