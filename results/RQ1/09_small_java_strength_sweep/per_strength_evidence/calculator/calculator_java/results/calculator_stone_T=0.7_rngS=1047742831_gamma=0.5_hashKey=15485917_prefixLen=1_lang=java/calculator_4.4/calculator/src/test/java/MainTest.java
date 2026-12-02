import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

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
        Main.main(new String[]{}); // Ensures main can run without errors
        List<String> history = Main.getHistory(); // Verify history is not corrupted
        assertNotNull(history);
        assertEquals(2, history.size(), "Expected two entries in history after running Main.main()");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual, "Expected (2+3*4) to be evaluated as 14");
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertFalse(history.isEmpty(), "History should contain an entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry for 2+3*4 should be \"2+3*4 = 14\"");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual, "Expected (2+3)*4.5 to be evaluated as 22.5");
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertFalse(history.isEmpty(), "History should contain an entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry for (2+3)*4.5 should be \"(2+3)*4.5 = 22.5\"");
    }

    @Test
    public void testErrorReportingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> {
                Main.evaluate("3/0"); // This should throw an IllegalArgumentException
            }
        );
        assertNotNull(exception.getMessage(), "Exception should have a non-null message");
        assertTrue(exception.getMessage().contains("Division by zero"), "Exception should mention division by zero");

        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertFalse(history.isEmpty(), "History should contain an entry");
        assertFalse(history.contains("3/0 = NaN"), "History should not contain an entry for failed evaluation");
    }

    @Test
    public void testUnaryMinusHandling() {
        BigDecimal expected = new BigDecimal("-15");
        BigDecimal actual = Main.evaluate("-(3+12)");
        assertEquals(expected, actual, "Expected -(3+12) to be evaluated as -15");
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertFalse(history.isEmpty(), "History should contain an entry");
        assertEquals("-(3+12) = -15", history.get(0), "History entry for -(3+12) should be \"-(3+12) = -15\"");
    }

    @Test
    public void testHistoryClearing() {
        Main.evaluate("2+2");
        Main.clearHistory(); // Clears the history
        List<String> history = Main.getHistory(); // Retrieves history
        assertNotNull(history);
        assertTrue(history.isEmpty(), "History should be empty after clearing");
    }
}