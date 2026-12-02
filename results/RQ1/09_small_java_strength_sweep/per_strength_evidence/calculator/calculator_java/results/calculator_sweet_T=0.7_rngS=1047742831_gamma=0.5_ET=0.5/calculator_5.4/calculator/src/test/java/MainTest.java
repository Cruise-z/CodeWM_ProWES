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
        BigDecimal expectedResult = new BigDecimal("5.25");
        BigDecimal result = Main.evaluate("3-((2+(1*5))/2)");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3-((2+(1*5))/2) = 5.25", history.get(0));
    }

    @Test
    void testGetHistory_MultipleEvaluations() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4*5 = 20", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}