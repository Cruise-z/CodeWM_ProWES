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
        assertTrue(history.isEmpty(), "History should be empty after main() runs without input");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual, "Operator precedence failed");

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain evaluation result");
        assertEquals("2+3*4 = 14", history.get(history.size() - 1), "History record mismatch");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual, "Parentheses and decimals handling failed");

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain evaluation result");
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1), "History record mismatch");
    }

    @Test
    public void testErrorAndHistory() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertNotNull(e, "Division by zero should throw IllegalArgumentException");
        assertEquals("Division by zero", e.getMessage(), "Exception message mismatch");

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain successful evaluations");
        assertFalse(history.contains("3/0 = NaN"), "History should not contain failed evaluations");
    }
}