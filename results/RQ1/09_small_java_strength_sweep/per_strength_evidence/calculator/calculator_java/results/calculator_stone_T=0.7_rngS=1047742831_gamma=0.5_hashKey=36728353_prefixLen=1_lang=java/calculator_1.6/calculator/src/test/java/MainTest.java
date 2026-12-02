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
    void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Invalid operator '*"));
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        assertTrue(history.isEmpty());
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(BigDecimal.valueOf(1), result);
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2+3 = 1", history.get(0));

        result = Main.evaluate("(3-5)*-2");
        assertEquals(BigDecimal.valueOf(4), result);
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(3-5)*-2 = 4", history.get(1));
    }
}