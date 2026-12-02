import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensures history is clean at start of every test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensures history is clean at end of every test
    }

    @Test
    public void testBasicEvaluationWithoutParentheses() {
        BigDecimal expected = new BigDecimal("26");
        BigDecimal actual = Main.evaluate("2 + 3 * 4 + 3");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2 + 3 * 4 + 3 = 26"));
    }

    @Test
    public void testParenthesesAndMultiplication() {
        BigDecimal expected = new BigDecimal("25.5");
        BigDecimal actual = Main.evaluate("2 + (3 * 4.5)");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2 + (3 * 4.5) = 25.5"));
    }

    @Test
    public void testDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, () -> {
                Main.evaluate("3 / 0");
            }
        );
        
        assertNotNull(exception.getMessage());
        assertFalse(exception.getMessage().isEmpty());
        
        List<String> history = Main.getHistory();
        assertFalse(history.contains("3 / 0 = NaN"), "Division by zero should not log to history");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-15");
        BigDecimal actual = Main.evaluate("-15");
        assertEquals(expected, actual);

        expected = new BigDecimal("3");
        actual = Main.evaluate("2 - -1");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("-15 = -15"));
        assertTrue(history.contains("2 - -1 = 3"));
    }

    @Test
    public void testComplexExpressionWithMultipleParentheses() {
        BigDecimal expected = new BigDecimal("213");
        BigDecimal actual = Main.evaluate("2 * ((2 + 3) * 4 + 3) - 3");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2 * ((2 + 3) * 4 + 3) - 3 = 213"));
    }
}