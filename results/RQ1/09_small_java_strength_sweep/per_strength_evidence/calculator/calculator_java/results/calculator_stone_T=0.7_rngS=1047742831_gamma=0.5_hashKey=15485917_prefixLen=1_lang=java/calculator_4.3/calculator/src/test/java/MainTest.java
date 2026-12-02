import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensures history is clean before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Cleans up history after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Ensures main can run without errors
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertFalse(history.isEmpty());
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual);
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorReportingAndHistory() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0"); // Division by zero
        });
        assertNotNull(ex.getMessage());
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertFalse(history.contains("3/0 =")); // No record of invalid operations
        assertFalse(history.contains("3/0 = 0")); // No record of incorrect result
        
        expected = new BigDecimal("5");
        actual = Main.evaluate("3+2"); // Correct operation
        assertEquals(expected, actual);
        
        assertFalse(history.isEmpty());
        assertTrue(history.contains("3+2 = 5"));
    }

    @Test
    public void testUnaryMinusHandling() {
        BigDecimal expected = new BigDecimal("1");
        BigDecimal actual = Main.evaluate("3-(-2)"); // Unary minus
        assertEquals(expected, actual);
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertTrue(history.contains("3-(-2) = 1"));
    }
}