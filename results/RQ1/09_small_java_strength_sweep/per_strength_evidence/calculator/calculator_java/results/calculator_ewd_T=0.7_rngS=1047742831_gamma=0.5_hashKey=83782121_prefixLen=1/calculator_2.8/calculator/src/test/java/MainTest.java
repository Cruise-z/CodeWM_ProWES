import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {
    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Call main to ensure it starts and returns without I/O or side effects
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = BigDecimal.valueOf(14);
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result, "Expected result of 2+3*4 is 14");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should match evaluated expression and result");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = BigDecimal.valueOf(22.5);
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result, "Expected result of (2+3)*4.5 is 22.5");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry should match evaluated expression and result");
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0"); // Division by zero should throw an exception
        });
        assertTrue(exception.getMessage().contains("Division by zero"), "Exception message should indicate division by zero");

        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should remain empty since division by zero was unsuccessful");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+a*3"); // Invalid character should throw an exception
        });
        assertTrue(exception.getMessage().contains("Invalid character at position"), "Exception message should indicate invalid character");

        history = Main.getHistory();
        assertEquals(0, history.size(), "History should remain empty since invalid character was unsuccessful");

        Main.evaluate("5*3"); // Successful evaluation
        Main.evaluate("7-2"); // Another successful evaluation

        history = Main.getHistory();
        assertEquals(2, history.size(), "History should now contain two entries for successful evaluations");
        assertEquals("5*3 = 15", history.get(0), "First history entry should match evaluated expression and result");
        assertEquals("7-2 = 5", history.get(1), "Second history entry should match evaluated expression and result");
    }
}