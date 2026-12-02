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
    void testMainMethodDeterministicDemo() {
        // Call the main method and verify history to ensure deterministic behavior
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should have recorded the evaluation from main method");

        // Verify specific evaluations if you can infer the expected output from main method logic
        // Example assertion would look something like this:
        // assertTrue(history.contains("expectedExpression = expectedResult"));
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test simple operation with correct precedence handling
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression containing parentheses and decimal numbers
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testEvaluateDivisionByZero() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Verify history was not updated because of the exception
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0"));
    }

    @Test
    void testGetHistoryAndClearHistory() {
        // Populate history with some test evaluations
        Main.evaluate("3+4");
        Main.evaluate("5-3");
        // Verify initial state
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        // Clear history
        Main.clearHistory();
        // Verify history is empty
        assertTrue(Main.getHistory().isEmpty());
    }
}