import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Ensure it runs without errors
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after running Main.main()");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual, "Expected result for '2+3*4' should be 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry for '2+3*4' should be '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual, "Expected result for '(2+3)*4.5' should be 22.5");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry for '(2+3)*4.5' should be '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorHandling() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("2/0"),
            "Should throw IllegalArgumentException for division by zero"
        );
        assertNotNull(exception.getMessage(), "Exception should have a non-null message");
        assertTrue(exception.getMessage().contains("Division by zero"), "Exception message should contain 'Division by zero'");

        exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("2+*3"),
            "Should throw IllegalArgumentException for malformed expression"
        );
        assertNotNull(exception.getMessage(), "Exception should have a non-null message");
        assertTrue(exception.getMessage().contains("Unexpected character '*'), "Exception message should contain 'Unexpected character '*'");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after encountering errors");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal actual = Main.evaluate("-1+2");
        assertEquals(expected, actual, "Expected result for '-1+2' should be -1");

        expected = new BigDecimal("3");
        actual = Main.evaluate("2-(-1)");
        assertEquals(expected, actual, "Expected result for '2-(-1)' should be 3");

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain two entries");
        assertEquals("-1+2 = -1", history.get(0), "First history entry for '-1+2' should be '-1+2 = -1'");
        assertEquals("2-(-1) = 3", history.get(1), "Second history entry for '2-(-1)' should be '2-(-1) = 3'");
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearing");
    }
}