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
    public void testBasicRuntimeWireup() {
        Main.main(new String[]{}); // Ensures main runs without errors
        List<String> history = Main.getHistory(); // After main, we expect history is unchanged
        assertTrue(history.isEmpty(), "History should be empty after main runs without evaluation.");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual, "Expected 14 for '2+3*4'. Actual: " + actual.toString());
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain '2+3*4 = 14'. Actual: " + history.toString());
        assertEquals(1, history.size(), "History size should be 1 after evaluating one expression. Size: " + history.size().toString());
        assertEquals("2+3*4 = 14", history.get(0), "History record incorrect. Expected '2+3*4 = 14'. Actual: '" + history.get(0) + "'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual, "Expected 22.5 for '(2+3)*4.5'. Actual: " + actual.toString());
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain '(2+3)*4.5 = 22.5'. Actual: " + history.toString());
        assertEquals(1, history.size(), "History size should be 1 after evaluating one expression. Size: " + history.size().toString());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History record incorrect. Expected '(2+3)*4.5 = 22.5'. Actual: '" + history.get(0) + "'");
    }

    @Test
    public void testErrorReportingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> {
                Main.evaluate("2/0"); // This should throw an IllegalArgumentException
            }
        );
        
        assertNotNull(exception.getMessage(), "Expected non-null error message for '2/0'. Actual: null");
        assertTrue(exception.getMessage().contains("Division by"), "Expected error message to contain 'Division by'. Actual: '" + exception.getMessage() + "'");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation of '2/0'. Actual: " + history.toString());
    }

    @Test
    public void testHistoryOnlySuccessfulEvals() {
        try {
            // First, evaluate an expression successfully
            BigDecimal expected = new BigDecimal("3");
            BigDecimal actual = Main.evaluate("2+1");
            assertEquals(expected, actual, "Expected 3 for '2+1'. Actual: " + actual.toString());
            
            // Now, evaluate an invalid expression
            Main.evaluate("2/0"); // This should throw an IllegalArgumentException
        } catch (IllegalArgumentException ignored) {
            // Ignore exceptions for the test setup
        }

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain '2+1 = 3'. Actual: " + history.toString());
        assertEquals(1, history.size(), "History size should be 1 after evaluating one successful and one invalid expression. Size: " + history.size().toString());
        assertEquals("2+1 = 3", history.get(0), "History record incorrect. Expected '2+1 = 3'. Actual: '" + history.get(0) + "'");
    }
}