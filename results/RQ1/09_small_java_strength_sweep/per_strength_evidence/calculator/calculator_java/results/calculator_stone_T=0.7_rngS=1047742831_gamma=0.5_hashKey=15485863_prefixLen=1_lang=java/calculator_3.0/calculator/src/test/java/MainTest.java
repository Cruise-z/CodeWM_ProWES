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

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*(4-5)/0"));

        BigDecimal validResult = Main.evaluate("2+3*(4-5)");
        assertEquals(new BigDecimal("-1"), validResult);

        history = Main.getHistory();
        assertTrue(history.contains("2+3*(4-5) = -1")); // Valid expression is recorded
        assertTrue(history.size() == 1); // Error expression is not recorded
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result1 = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result1);

        BigDecimal result2 = Main.evaluate("2-(-3)");
        assertEquals(new BigDecimal("5"), result2);

        BigDecimal result3 = Main.evaluate("2*(-3)");
        assertEquals(new BigDecimal("-6"), result3);

        BigDecimal result4 = Main.evaluate("2-3*(-4)");
        assertEquals(new BigDecimal("14"), result4);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"));
        assertTrue(history.contains("2-(-3) = 5"));
        assertTrue(history.contains("2*(-3) = -6"));
        assertTrue(history.contains("2-3*(-4) = 14"));
    }
}