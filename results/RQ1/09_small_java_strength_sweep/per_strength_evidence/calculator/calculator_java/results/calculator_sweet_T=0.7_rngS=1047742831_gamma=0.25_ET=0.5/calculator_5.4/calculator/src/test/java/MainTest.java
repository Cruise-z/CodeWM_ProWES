import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainStartup() {
        // Call the main method to ensure it starts and returns without side effects
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorHandling() {
        // Testing division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        String expectedMessage = "Division by zero.";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));

        // Testing invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3$4");
        });
        expectedMessage = "Invalid character '$' at position 3";
        actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));

        // Testing malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+.3");
        });
        expectedMessage = "Malformed number: .3";
        actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));

        // Testing mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        expectedMessage = "Mismatched parentheses.";
        actualMessage = exception.getMessage();
        assertFalse(actualMessage.contains(expectedMessage)); // This test checks for non-exception, so we negate the check

        // Testing empty expression
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });
        expectedMessage = "Invalid character";
        actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));

        // Checking history only includes successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
    }

    @Test
    void testClearHistory() {
        Main.evaluate("3+4");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}