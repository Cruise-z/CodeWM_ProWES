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
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testEvaluateMalformedExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+2*");
        });
        assertTrue(exception.getMessage().startsWith("Malformed expression"));
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testEvaluateMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)*3+");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testEvaluateUnaryMinus() {
        BigDecimal result = Main.evaluate("-1+2");
        assertEquals(BigDecimal.valueOf(1), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1+2 = 1", history.get(0));
    }

    @Test
    void testMultipleEvaluations() {
        Main.evaluate("3+4");
        Main.evaluate("5*6");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3+4 = 7", history.get(0));
        assertEquals("5*6 = 30", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("7-2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}