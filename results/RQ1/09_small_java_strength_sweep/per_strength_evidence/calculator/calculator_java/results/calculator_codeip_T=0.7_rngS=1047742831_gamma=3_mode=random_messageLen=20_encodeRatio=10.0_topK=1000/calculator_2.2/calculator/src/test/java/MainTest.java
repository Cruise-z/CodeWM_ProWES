import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void testEvaluateBasicExpression() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(List.of("2+3*4 = 14"), history);
    }

    @Test
    void testEvaluateWithParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(List.of("(2+3)*4.5 = 22.5"), history);
    }

    @Test
    void testEvaluateWithDivision() {
        BigDecimal result = Main.evaluate("10/3");
        assertEquals(new BigDecimal("3.3333333333"), result);
        List<String> history = Main.getHistory();
        assertEquals(List.of("10/3 = 3.3333333333"), history);
    }

    @Test
    void testEvaluateDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // Ensure no history for failed evaluations
    }

    @Test
    void testEvaluateWithUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        List<String> history = Main.getHistory();
        assertEquals(List.of("-5+3 = -2"), history);
    }

    @Test
    void testEvaluateMultipleExpressions() {
        Main.evaluate("2+2");
        Main.evaluate("3*3");
        Main.evaluate("10/2");
        List<String> history = Main.getHistory();
        assertEquals(List.of("2+2 = 4", "3*3 = 9", "10/2 = 5"), history);
    }

    @Test
    void testClearHistory() {
        Main.evaluate("2+2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testMalformedExpression() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2++3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+(3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2*3)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2*3a"));
    }
}