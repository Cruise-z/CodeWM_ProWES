import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    @BeforeEach
    public void setUp() {
        // Clear the history before each test
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception divisionException = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
        assertEquals("Attempt to divide by zero", divisionException.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be empty because of the division by zero error

        Exception malformedExpressionException = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3$"));
        assertEquals("Unexpected character '$' at position 3", malformedExpressionException.getMessage());

        Exception mismatchedParenthesesException = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*)4"));
        assertEquals("Unexpected character '*' at position 5", mismatchedParenthesesException.getMessage());
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("(4+5)*2");

        List<String> initialHistory = Main.getHistory();
        assertEquals(2, initialHistory.size());

        Main.clearHistory();

        List<String> clearedHistory = Main.getHistory();
        assertEquals(0, clearedHistory.size());
    }

    @Test
    public void testMultipleSuccessfulEvaluations() {
        BigDecimal result1 = Main.evaluate("2+3");
        BigDecimal result2 = Main.evaluate("(4+5)*2");

        assertEquals(new BigDecimal("5"), result1);
        assertEquals(new BigDecimal("18"), result2);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("(4+5)*2 = 18", history.get(1));
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2+3 = 1", history.get(0));
    }

    @Test
    public void testNegativeDecimal() {
        BigDecimal result = Main.evaluate("-2.5*3");
        assertEquals(new BigDecimal("-7.5"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2.5*3 = -7.5", history.get(0));
    }

    @Test
    public void testDivisionWithDecimals() {
        BigDecimal result = Main.evaluate("2/3");
        assertEquals(new BigDecimal("0.6666666667"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2/3 = 0.6666666667", history.get(0));
    }
}