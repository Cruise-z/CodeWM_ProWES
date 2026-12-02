import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensures history is clean at start of every test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensures history is clean at end of every test
    }

    @Test
    public void testBasicEvaluationWithoutParentheses() {
        BigDecimal expected = new BigDecimal("26");
        BigDecimal actual = Main.evaluate("2 + 3 * 4 + 3 * 4");
        assertEquals(expected, actual);
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2 + 3 * 4 + 3 * 4 = 26"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(expected, actual);
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("(2 + 3) * 4.5 = 22.5"));
    }

    @Test
    public void testDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> {
                Main.evaluate("3 / 0"); // This should throw
            }
        );
        
        assertNotNull(exception.getMessage());
        assertFalse(exception.getMessage().isEmpty());
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertFalse(history.contains("3 / 0 = NaN"));  // Division should have thrown, so no entry in history
        assertFalse(exception.getMessage(), exception.getMessage().contains("NaN"));  // Division should have thrown, so no entry in history
        assertFalse(exception.getMessage(), exception.getMessage().contains("Infinity"));  // Division should have thrown, so no entry in history
        assertFalse(exception.getMessage(), exception.getMessage().contains("-Infinity"));  // Division should have thrown, so no entry in history
        assertFalse(exception.getMessage(), exception.getMessage().contains("#DIV/0!"));  // Division should have thrown, so no entry in history
        assertFalse(exception.getMessage(), exception.getMessage().contains("#DIV/0!"));
    }

    @Test
    public void testUnaryMinusHandling() {
        BigDecimal expected = new BigDecimal("-15");
        BigDecimal actual = Main.evaluate("-15");
        assertEquals(expected, actual);
        
        expected = new BigDecimal("-15");
        actual = Main.evaluate("-15 + 0"); // Unary minus treated as positive number negation
        assertEquals(expected, actual);
        
        expected = new BigDecimal("25");
        actual = Main.evaluate("30 - -5"); // Unary minus treated as positive number negation
        assertEquals(expected, actual);
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("-15 = -15"));
        assertTrue(history.contains("-15 + 0 = -15"));
        assertTrue(history.contains("30 - -5 = 25"));
    }

    @Test
    public void testHistoryClearing() {
        Main.evaluate("2 + 3");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertTrue(history.isEmpty());
        
        Main.evaluate("3 + 4");
        Main.clearHistory();

        List<String> newHistory = Main.getHistory();
        assertNotNull(newHistory);
        assertTrue(newHistory.isEmpty());
        
        assertNotSame(newHistory, history, "History object reference should have changed upon clearing and then re-evaluation");

    }

    @Test
    public void testEmptyHistoryBeforeEvals(){
        List<String> newHistory = Main.getHistory();

        assertNotNull(newHistory);
        assertTrue(newHistory.isEmpty());

    }

}