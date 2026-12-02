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
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Ensure no history was recorded for the failed evaluation
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Test valid evaluation to ensure history works
        Main.evaluate("10/2");
        assertEquals(1, history.size());
        assertEquals("10/2 = 5", history.get(0));

        // Test another valid evaluation
        Main.evaluate("3+4");
        assertEquals(2, history.size());
        assertEquals("3+4 = 7", history.get(1));
    }
}