import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected.toPlainString(), result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected.toPlainString(), result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation
    }

    @Test
    public void testErrorHandlingInvalidCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4@");
        });
        assertEquals("Invalid character at position 7: @", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        Main.evaluate("10-2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be cleared
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-2");
        BigDecimal result = Main.evaluate("-2");
        assertEquals(expected.toPlainString(), result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals("-2 = -2", history.get(history.size() - 1));

        expected = new BigDecimal("5");
        result = Main.evaluate("10--5");
        assertEquals(expected.toPlainString(), result.toPlainString());
        history = Main.getHistory();
        assertEquals("10--5 = 5", history.get(history.size() - 1));
    }
}