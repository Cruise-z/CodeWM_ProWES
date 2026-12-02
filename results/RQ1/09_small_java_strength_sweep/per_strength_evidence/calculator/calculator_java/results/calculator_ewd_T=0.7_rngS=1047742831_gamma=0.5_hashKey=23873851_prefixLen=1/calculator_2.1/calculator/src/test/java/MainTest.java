import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        Main.clearHistory();
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
        Main.clearHistory();
    }

    @Test
    void testErrorReportingDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations should be recorded in history
    }

    @Test
    void testErrorReportingInvalidCharacter() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1$2"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluations should be recorded in history
    }

    @Test
    void testDeterministicDemo() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Expect two entries from the demo in main()
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        Main.clearHistory();
    }
}