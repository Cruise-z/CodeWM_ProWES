import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clear before each test
    }

    @Test
    public void testEvaluateWithOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateWithParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testEvaluateWithErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }

    @Test
    public void testEvaluateWithErrorHandlingInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10+*5");
        });
        assertTrue(exception.getMessage().startsWith("Invalid expression"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }

    @Test
    public void testEvaluateWithUnaryMinus() {
        BigDecimal result = Main.evaluate("-3+5");
        assertEquals(BigDecimal.valueOf(2), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-3+5 = 2", history.get(0));
    }

    @Test
    public void testEvaluateWithMultipleExpressions() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        Main.evaluate("6-1");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4*5 = 20", history.get(1));
        assertEquals("6-1 = 5", history.get(2));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}