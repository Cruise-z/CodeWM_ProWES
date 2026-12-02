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
    void testMainDemo() {
        // Call the main method to ensure it runs without errors
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test expression with operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression with parentheses and decimals
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandlingDivisionByZero() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Check that no erroneous entry was added to history
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testErrorHandlingMalformedExpression() {
        // Test malformed expression with invalid character
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4a");
        });
        assertEquals("Invalid character 'a' at position 6", exception.getMessage());
        // Check that no erroneous entry was added to history
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testErrorHandlingMismatchedParentheses() {
        // Test expression with mismatched parentheses
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses at position 6", exception.getMessage());
        // Check that no erroneous entry was added to history
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testClearHistory() {
        // Evaluate an expression to populate history
        Main.evaluate("2+3*4");
        // Clear history
        Main.clearHistory();
        // Check that history is empty
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}