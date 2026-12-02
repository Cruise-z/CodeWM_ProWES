import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected.toPlainString(), result.toPlainString());
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected.toPlainString(), result.toPlainString());
    }

    @Test
    public void testDivisionByZeroError() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
    }

    @Test
    public void testErrorAndHistory() {
        Main.clearHistory();

        // Valid expressions
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");

        // Invalid expression
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));

        // Check error message
        assertEquals("Division by zero", exception.getMessage());

        // Check history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-3");
        BigDecimal result = Main.evaluate("-3");
        assertEquals(expected.toPlainString(), result.toPlainString());
    }

    @Test
    public void testMultipleUnaryMinuses() {
        BigDecimal expected = new BigDecimal("-5");
        BigDecimal result = Main.evaluate("-(5-(-3))");
        assertEquals(expected.toPlainString(), result.toPlainString());
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");

        List<String> historyBeforeClear = Main.getHistory();
        assertEquals(2, historyBeforeClear.size());

        Main.clearHistory();

        List<String> historyAfterClear = Main.getHistory();
        assertEquals(0, historyAfterClear.size());
    }
}