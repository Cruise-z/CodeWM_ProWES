import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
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
    void testErrorReporting() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero error", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(a-3)*4");
        });
        assertEquals("Invalid character at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+5");
        });
        assertEquals("Mismatched parenthesis", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations, hence no history
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3*4");
        assertEquals(new BigDecimal("10"), result);

        result = Main.evaluate("(3+(-2))*4");
        assertEquals(new BigDecimal("4"), result);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("-2+3*4 = 10", history.get(0));
        assertEquals("(3+(-2))*4 = 4", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be empty after clearHistory()
    }
}