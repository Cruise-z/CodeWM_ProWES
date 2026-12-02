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
        // This test ensures Main.main starts and returns without errors
        Main.main(new String[]{});
        assertTrue(true); // If we reach here, the test passed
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
    void testErrorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+*2");
        });
        assertTrue(exception.getMessage().contains("Invalid operator '*'"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+2)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No failed operations should be recorded in history
    }
}