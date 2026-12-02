import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testErrorHandlingAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should only record successful evaluations

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+(3-5)*4)")); // Mismatched parentheses
        assertTrue(history.isEmpty()); // History should only record successful evaluations

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*")); // Malformed expression
        assertTrue(history.isEmpty()); // History should only record successful evaluations
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"));

        result = Main.evaluate("2-(-3)");
        assertEquals(new BigDecimal("5"), result);

        history = Main.getHistory();
        assertTrue(history.contains("2-(-3) = 5"));

        result = Main.evaluate("2*(-3)");
        assertEquals(new BigDecimal("-6"), result);

        history = Main.getHistory();
        assertTrue(history.contains("2*(-3) = -6"));

        result = Main.evaluate("2*-3");
        assertEquals(new BigDecimal("-6"), result);

        history = Main.getHistory();
        assertTrue(history.contains("2*-3 = -6"));

        result = Main.evaluate("-2*3");
        assertEquals(new BigDecimal("-6"), result);

        history = Main.getHistory();
        assertTrue(history.contains("-2*3 = -6"));
    }
}