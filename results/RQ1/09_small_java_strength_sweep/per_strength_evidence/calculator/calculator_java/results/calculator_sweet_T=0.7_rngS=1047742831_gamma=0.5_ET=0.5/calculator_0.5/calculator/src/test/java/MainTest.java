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
        assertEquals(0, history.size()); // History should not contain failed evaluations
    }

    @Test
    void testEvaluateMultipleExpressions() {
        Main.evaluate("5+5");
        Main.evaluate("10-3");
        Main.evaluate("2*6");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10-3 = 7", history.get(1));
        assertEquals("2*6 = 12", history.get(2));
    }
}