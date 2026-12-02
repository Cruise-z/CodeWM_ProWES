import org.junit.jupiter.api.AfterEach;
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

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clean after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // This should run without throwing any exceptions
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after main() runs without evaluations");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result, "Expected result for '2+3*4' is 14");
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain an entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry for '2+3*4' should be '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result, "Expected result for '(2+3)*4.5' is 22.5");
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain an entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry for '(2+3)*4.5' should be '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorAndHistory() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0"); // This should throw an IllegalArgumentException
        });
        assertNotNull(ex.getMessage(), "Exception should have a non-null message");
        assertTrue(ex.getMessage().contains("Division by zero"), "Exception message should contain 'Division by zero'");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation");

        // Now test successful evaluation and then failure
        Main.evaluate("3+2"); // This should succeed and add to history
        List<String> beforeFailureHistory = Main.getHistory();
        assertFalse(beforeFailureHistory.isEmpty(), "History should contain an entry after successful evaluation");
        assertEquals("3+2 = 5", beforeFailureHistory.get(0), "History entry for '3+2' should be '3+2 = 5'");

        ex = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+2/0"); // This should throw an IllegalArgumentException
        });
        assertNotNull(ex.getMessage(), "Exception should have a non-null message");
        assertTrue(ex.getMessage().contains("Division by zero"), "Exception message should contain 'Division by zero'");

        List<String> afterFailureHistory = Main.getHistory();
        assertEquals(beforeFailureHistory, afterFailureHistory, "History should remain the same after failed evaluation");
    }
}