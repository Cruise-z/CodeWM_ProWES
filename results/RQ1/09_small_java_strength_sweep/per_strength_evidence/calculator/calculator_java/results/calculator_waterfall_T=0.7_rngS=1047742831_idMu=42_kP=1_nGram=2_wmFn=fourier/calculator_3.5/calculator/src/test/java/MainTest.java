import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testEvaluate_OperatorPrecedence() throws IllegalArgumentException {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() throws IllegalArgumentException {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));
    }

    @Test
    void testEvaluate_DivisionByZero() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // History should not record the failed expression
        assertEquals(2, Main.getHistory().size());
    }

    @Test
    void testClearHistory() throws IllegalArgumentException {
        Main.evaluate("1+2");
        assertEquals(3, Main.getHistory().size());
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}