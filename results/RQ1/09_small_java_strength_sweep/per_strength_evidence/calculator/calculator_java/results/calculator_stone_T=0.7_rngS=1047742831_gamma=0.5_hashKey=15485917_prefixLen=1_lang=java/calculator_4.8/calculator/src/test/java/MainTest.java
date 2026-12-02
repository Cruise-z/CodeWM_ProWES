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
    public void testBasicRuntimeWireup() {
        Main.main(new String[]{});  // Ensures main() runs without errors
        List<String> history = Main.getHistory(); // Check that history is maintained
        assertNotNull(history);
        assertFalse(history.isEmpty()); // Expected some evaluations from main()
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);  // Assert correct result for precedence

        List<String> history = Main.getHistory(); // Check if history is updated correctly
        assertNotNull(history);
        assertFalse(history.isEmpty());
        assertEquals(1, history.size(), "Expected only one history entry");
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual);  // Assert correct result for precedence

        List<String> history = Main.getHistory(); // Check if history is updated correctly
        assertNotNull(history);
        assertFalse(history.isEmpty());
        assertEquals(1, history.size(), "Expected only one history entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorReportingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> {
                Main.evaluate("3/0");  // This should cause a division by zero error
            }
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory(); // Check if history is not corrupted
        assertNotNull(history);
        assertTrue(history.isEmpty(), "Expected no entries in history due to the error");
    }

    @Test
    public void testErrorReportingUnexpectedCharacter() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> {
                Main.evaluate("2+*5");  // This should cause a malformed operator error
            }
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Unexpected character '*"));

        List<String> history = Main.getHistory(); // Check if history is not corrupted
        assertNotNull(history);
        assertTrue(history.isEmpty(), "Expected no entries in history due to the error");
    }

    @Test
    public void testErrorReportingMismatchedParentheses() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> {
                Main.evaluate("2+5)");  // This should cause a malformed operator error
            }
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Unmatched parenthesis"));

        List<String> history = Main.getHistory(); // Check if history is not corrupted
        assertNotNull(history);
        assertTrue(history.isEmpty(), "Expected no entries in history due to the error");
    }

    @Test
    public void testUnaryMinusHandling() {
        BigDecimal expected = new BigDecimal("-15");
        BigDecimal actual = Main.evaluate("-(3+12)");  // This should correctly handle the unary minus
        assertEquals(expected, actual);  // Assert correct result for unary minus
        
        List<String> history = Main.getHistory(); // Check if history is updated correctly
        assertNotNull(history);
        assertFalse(history.isEmpty());
        assertEquals(1, history.size(), "Expected only one history entry");
        assertEquals("-(3+12) = -15", history.get(0));
    }

    @Test
    public void testHistoryPersistence() {
        Main.clearHistory(); // Start fresh
        Main.evaluate("3+4");
        Main.evaluate("2*2");  // Multiple evaluations
        
        List<String> history = Main.getHistory(); // Check if history is updated correctly
        assertNotNull(history);
        assertFalse(history.isEmpty());
        assertEquals(2, history.size(), "Expected two history entries");
        assertEquals("3+4 = 7", history.get(0));
        assertEquals("2*2 = 4", history.get(1));

        Main.clearHistory(); // Verify history can be cleared
        List<String> clearedHistory = Main.getHistory(); // Check if history is updated correctly
        assertNotNull(clearedHistory);
        assertTrue(clearedHistory.isEmpty(), "Expected no entries after clearing history");
    }
}