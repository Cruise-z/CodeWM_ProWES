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
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Ensure history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4#");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        // Ensure history only contains successful evaluations
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*.4");
        });
        assertTrue(exception.getMessage().contains("Malformed number"));

        // Ensure history only contains successful evaluations
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Ensure history only contains successful evaluations
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test successful evaluation after errors
        result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }
}