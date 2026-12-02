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
        // Example assertion would look something like this:
        // assertTrue(history.contains("expectedExpression = expectedResult"));
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Testing basic operator precedence with "2+3*4"
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "Operator precedence not correctly respected");

        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"), "History not updated correctly after successful evaluation");
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Testing usage of parentheses and decimal handling with "(2+3)*4.5"
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Parentheses or decimal handling incorrect");

        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History not updated correctly after successful evaluation");
    }

    @Test
    void testEvaluateDivisionByZero() {
        // Testing division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        }, "Division by zero should throw IllegalArgumentException");

        // Verify exception message
        assertNotNull(exception.getMessage(), "Exception message is null");
        assertEquals("Division by zero", exception.getMessage(), "Exception message is incorrect");

        // Verify history was not updated because of the failed evaluation
        List<String> history = Main.getHistory();
        assertFalse(history.contains("3/0 "), "History was incorrectly updated after failing to evaluate expression containing division by zero");
    }
}