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
        assertFalse(history.isEmpty()); // Expected some evaluations from the demo
        assertEquals(2, history.size(), "Demo in main() is expected to execute exactly two expressions");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size(), "Expected one record for the evaluated expression");
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual.setScale(expected.scale(), expected.roundingMode()));

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size(), "Expected one record for the evaluated expression");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorReportingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, () -> {
                Main.evaluate("3/0"); // Division by zero should throw
            }
        );
        
        assertNotNull(exception);
        assertEquals("Division by zero at position 3", exception.getMessage());

        List<String> history = Main.getHistory(); // Division failure should not add to history
        assertTrue(history.isEmpty());
    }

    @Test
    public void testErrorReportingUnexpectedCharacters() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, () -> {
                Main.evaluate("3&5"); // Unexpected character should throw
            }
        );
        
        assertNotNull(exception);
        assertEquals("Unexpected character '&' at position 3", exception.getMessage());

        List<String> history = Main.getHistory(); // Parsing failure should not add to history
        assertTrue(history.isEmpty());
    }

    @Test
    public void testErrorReportingUnmatchedParentheses() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, () -> {
                Main.evaluate("3+(5"); // Unmatched parenthesis
            }
        );
        
        assertNotNull(exception);
        assertEquals("Unmatched parenthesis", exception.getMessage());

        List<String> history = Main.getHistory(); // Parsing failure should not add to history
        assertTrue(history.isEmpty());
        
        exception = assertThrows(
            IllegalArgumentException.class, () -> {
                Main.evaluate("3)"); // Unmatched parenthesis
            }
        );
        
        assertNotNull(exception);
        assertEquals("Unmatched parenthesis", exception.getMessage());

        List<String> newHistory = Main.getHistory(); // Parsing failure should still have empty history
        assertTrue(newHistory.isEmpty());
        
        exception = assertThrows(
            IllegalArgumentException.class, () -> {
                Main.evaluate("3+(5+2)"); // Proper usage, for comparison
            }
        );
        
        assertNull(exception);  // No parsing failure, so no exceptions

        List<String> correctHistory = Main.getHistory(); // Correct usage adds to history
        assertFalse(correctHistory.isEmpty());
        assertEquals(1, correctHistory.size(), "Expected one record for the evaluated expression");
    }
}