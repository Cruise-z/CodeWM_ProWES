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

        // Verify specific evaluations that are expected in deterministic demo
        assertTrue(history.contains("2+3*4 = 14"), "History should contain evaluation of '2+3*4'");
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History should contain evaluation of '(2+3)*4.5'");
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test expression with correct operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "Operator precedence for expression '2+3*4' failed");

        // Verify history to ensure recording
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"), "History should have recorded '2+3*4 = 14'");
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression with parentheses and decimal
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Parentheses and decimal handling for expression '(2+3)*4.5' failed");

        // Verify history to ensure recording
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History should have recorded '(2+3)*4.5 = 22.5'");
    }

    @Test
    void testEvaluateDivisionByZero() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        }, "Division by zero should throw IllegalArgumentException");

        // Verify exception message
        assertEquals("Division by zero", exception.getMessage(), "Exception message for division by zero should be clear");

        // Verify history to ensure unsuccessful operations are not recorded
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0 "), "History should not record failed evaluation of '1/0'");
    }
}