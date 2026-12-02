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
        assertTrue(Main.getHistory().isEmpty(), "History should remain empty after main call without actual evaluations");
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "2+3*4 should evaluate to 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should match '2+3*4 = 14'");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should evaluate to 22.5");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry should match '(2+3)*4.5 = 22.5'");
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0"); // Division by zero should throw an exception
        });
        assertEquals("Division by zero", exception.getMessage(), "Exception message should indicate division by zero");

        Main.evaluate("5+5"); // Successful evaluation to ensure history records only successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry for successful evaluation");
        assertEquals("5+5 = 10", history.get(0), "History entry should match '5+5 = 10'");
    }
}