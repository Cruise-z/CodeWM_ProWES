
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test to ensure test isolation
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorReporting() {
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3/(3-3)")
        );
        assertTrue(exception.getMessage().contains("Division by zero."));
        
        // Verify that failed evaluation is not added to history
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testUnaryMinusHandling() {
        BigDecimal result1 = Main.evaluate("3-(-1)");
        assertEquals(new BigDecimal("4"), result1);
        BigDecimal result2 = Main.evaluate("-5");
        assertEquals(new BigDecimal("-5"), result2);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3-(-1) = 4", history.get(0));
        assertEquals("-5 = -5", history.get(1));
    }

    @Test
    public void testMalformedExpression() {
        Exception exception1 = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3++5")
        );
        assertTrue(exception1.getMessage().contains("Invalid character"));

        Exception exception2 = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3-.")
        );
        assertTrue(exception2.getMessage().contains("Malformed number"));

        Exception exception3 = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("(3-3)")
        );
        assertNotNull(exception3.getMessage());

        // Verify that failed evaluation is not added to history
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception1 = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("(3-3")
        );
        assertTrue(exception1.getMessage().contains("Mismatched parentheses: ')'"));

        Exception exception2 = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3-3)")
        );
        assertTrue(exception2.getMessage().contains("Mismatched parentheses: ')'"));

        Exception exception3 = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3-3*(")
        );
        assertTrue(exception3.getMessage().contains("Mismatched parentheses: ')'"));

        // Verify that failed evaluation is not added to history
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}