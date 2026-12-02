import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should not record failed evaluations
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        assertEquals(3, Main.getHistory().size());
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }

    @Test
    public void testMainFunctionality() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }
}