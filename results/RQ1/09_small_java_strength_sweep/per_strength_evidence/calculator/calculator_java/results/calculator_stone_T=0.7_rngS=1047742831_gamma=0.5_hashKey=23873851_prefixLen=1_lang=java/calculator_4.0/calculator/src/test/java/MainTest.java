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
        assertEquals(new BigDecimal("22.5000000000"), result); // BigDecimal maintains scale
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5000000000", history.get(0));
        Main.clearHistory();
    }

    @Test
    void testErrorAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // Division by zero, history is cleared
    }

    @Test
    void testDeterministicDemo() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Last division error doesn't record history
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5000000000", history.get(1));
        Main.clearHistory();
    }
}