import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testEvaluate_OperatorPrecedence() {
        BigDecimal expectedResult = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal expectedResult = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluate_DivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No entry should be added to history on error
    }

    @Test
    void testEvaluate_UnaryMinus() {
        BigDecimal expectedResult = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("-1");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1 = -1", history.get(0));
    }

    @Test
    void testEvaluate_ComplexExpression() {
        BigDecimal expectedResult = new BigDecimal("50");
        BigDecimal result = Main.evaluate("(-1 + 2 * (20 - -5)) / 2 * 4");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(-1 + 2 * (20 - -5)) / 2 * 4 = 50", history.get(0));
    }

    @Test
    void testGetHistory_AfterEvaluations() {
        Main.evaluate("3+5");
        Main.evaluate("2*3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3+5 = 8", history.get(0));
        assertEquals("2*3 = 6", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("3+5");
        Main.evaluate("2*3");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}