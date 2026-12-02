import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clear before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clear after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // This should run without errors and not produce I/O
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain entries after running Main.main()");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual, "Operator precedence failed");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain exactly one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry is incorrect");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual, "Parentheses and decimals handling failed");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain exactly one entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry is incorrect");
    }

    @Test
    public void testErrorHandling() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3/0"),
            "Division by zero should throw IllegalArgumentException"
        );
        assertNotNull(exception.getMessage(), "Exception should have a non-null message");
        assertTrue(exception.getMessage().contains("Division by zero"), "Exception message is incorrect");

        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should be empty as the evaluation failed");
    }

    @Test
    public void testHistoryClearing() {
        Main.evaluate("2+2");
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain an entry");

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertTrue(clearedHistory.isEmpty(), "History should be cleared");
    }
}