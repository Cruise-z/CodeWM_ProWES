import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testErrorHandling_DivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation in history
    }

    @Test
    void testClearHistory() {
        Main.evaluate("10+20");
        Main.evaluate("30-10");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be cleared
    }

    @Test
    void testDeterministicDemo() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Two evaluations should be recorded in history
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        Main.clearHistory(); // Clean up after the test
    }

    @Test
    void testUnmatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
    }

    @Test
    void testInvalidCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4%");
        });
        assertEquals("Invalid character at position 7", exception.getMessage());
    }

    @Test
    void testMalformedNumber() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*.4");
        });
        assertEquals("Malformed number at position 3", exception.getMessage());
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+10");
        assertEquals(new BigDecimal("5"), result);
        List<String> history = Main.getHistory();
        assertEquals("-5+10 = 5", history.get(history.size() - 1));
    }
}