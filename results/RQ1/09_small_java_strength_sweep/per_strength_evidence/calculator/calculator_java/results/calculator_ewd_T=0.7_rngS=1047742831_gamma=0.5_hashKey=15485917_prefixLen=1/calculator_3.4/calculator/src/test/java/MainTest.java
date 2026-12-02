import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clean after each test
    }

    @Test
    public void testBasicPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected.toPlainString(), actual.toPlainString());
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected.toPlainString(), actual.toPlainString());
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero detected with divisor"));
    }

    @Test
    public void testHistoryOnlySuccessfulEvaluations() {
        Main.evaluate("2+2"); // Success
        Main.evaluate("3/0"); // Fail
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size());
        assertEquals("2+2 = 4", history.get(0));
    }
}