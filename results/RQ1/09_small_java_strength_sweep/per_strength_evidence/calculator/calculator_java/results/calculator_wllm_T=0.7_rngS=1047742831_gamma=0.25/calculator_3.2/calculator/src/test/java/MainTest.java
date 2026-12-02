
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Testing 2 + 3 * 4, which should result in 14
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing (2 + 3) * 4.5, which should result in 22.5
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        // Testing division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        
        // Check that failed evaluation didn't record anything in history
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Testing another valid evaluation
        Main.evaluate("3-2");
        Main.evaluate("3-1*2");

        // Check history with valid entries
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3-2 = 1", history.get(0));
        assertEquals("3-1*2 = 1", history.get(1));
    }
}