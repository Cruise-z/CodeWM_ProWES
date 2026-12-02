import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void basicRuntimeWiring() {
        // This test just ensures Main.main runs without errors
        Main.main(new String[]{});
    }

    @Test
    void operatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void parenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void errorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+2");
        });
        assertTrue(exception.getMessage().contains("Mismatched parenthesis"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+*5");
        });
        assertTrue(exception.getMessage().contains("Unexpected operator * at"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations, history should be empty
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed.");
        }
    }
}