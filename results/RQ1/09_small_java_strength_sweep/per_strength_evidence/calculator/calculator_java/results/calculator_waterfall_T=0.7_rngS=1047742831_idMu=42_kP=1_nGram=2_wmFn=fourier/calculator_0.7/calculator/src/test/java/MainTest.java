import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main runs without errors
        Main.main(new String[]{});
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));
        
        // Ensure that the history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test with a valid expression
        Main.evaluate("5-2");
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("5-2 = 3", history.get(0));

        // Test with another invalid expression
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+(2*");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        // Ensure that the history still only contains the previous successful evaluation
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("5-2 = 3", history.get(0));
    }
}