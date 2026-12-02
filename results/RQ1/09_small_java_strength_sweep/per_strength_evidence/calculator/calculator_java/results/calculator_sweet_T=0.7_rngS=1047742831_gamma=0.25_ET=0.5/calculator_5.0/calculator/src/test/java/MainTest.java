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

        // Verify specific evaluations if you can infer the expected output from your testMain()
        // Example assertion would look something like this for deterministic evaluations done in main():
        // assertTrue(history.contains("2+3*4 = 14"));
        // assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0"));
    }

    @Test
    void testInvalidInputCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3$");
        });
        assertEquals("Invalid character '$' at position 1", exception.getMessage());
        List<String> history = Main.getHistory();
        assertFalse(history.contains("3$"));
    }

    @Test
    void testMalformedNumber() {
        Exception exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate(".4.");
        });
        // No check for history as the exception happens before evaluation
    }

    @Test
    void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(4/2)+2)");
        });
        assertEquals("Mismatched parentheses found", exception.getMessage());
        List<String> history = Main.getHistory();
        assertFalse(history.contains("(4/2)+2)"));

        // Additional mismatch check for open parenthesis
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("((3-3");
        });
        assertEquals("Mismatched parentheses found", exception.getMessage());
        assertFalse(history.contains("((3-3"));
    }

    @Test
    void testSuccessOnlyRecordsInHistory() {
        Main.evaluate("3-3");
        Main.evaluate("(4/2)+2");
        Main.evaluate("3-3");
        Main.evaluate(".42/.2");  // This one might pass and we want its success in history too
        Main.evaluate(".4.");     // This one might fail and we want its error in exception but absence in history

        // Verify success history only includes passed operations
        List<String> history = Main.getHistory();
        assertFalse(history.contains(".4."));
        assertTrue(history.contains("3-3 = 0"));
        assertTrue(history.contains("(4/2)+2 = 4"));
        assertTrue(history.contains(".42/.2 = 2.1"));
    }
}