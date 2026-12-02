import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result, "Expression 2+3*4 should evaluate to 14");
        
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry after evaluation");
        assertEquals("2+3*4 = 14", history.get(0), "History should record the correct result");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result, "Expression (2+3)*4.5 should evaluate to 22.5");
        
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry after evaluation");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History should record the correct result");
    }

    @Test
    void testErrorAndHistory() {
        // Division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"), "Expression 5/0 should throw an IllegalArgumentException");

        // Malformed number
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5.5.5"), "Expression 5.5.5 should throw an IllegalArgumentException");

        // Mismatched parenthesis
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3*4"), "Expression (2+3*4 should throw an IllegalArgumentException");

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should remain empty on error");
    }

    @Test
    void testDeterministicDemo() {
        // This should run successfully without throwing any exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}), "Deterministic demo in main should run successfully without errors");

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain two entries after demo");
        assertEquals("2+3*4 = 14", history.get(0), "First entry in history should be correct");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "Second entry in history should be correct");
    }
}