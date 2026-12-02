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
    void testEvaluate_OperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testEvaluate_ErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5+*3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(3+5"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3+5)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("abc"));

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
        assertEquals(2, history.size()); // Only successful evaluations are recorded
    }

    @Test
    void testEvaluate_DivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
        assertEquals(2, history.size()); // Only successful evaluations are recorded
    }
}