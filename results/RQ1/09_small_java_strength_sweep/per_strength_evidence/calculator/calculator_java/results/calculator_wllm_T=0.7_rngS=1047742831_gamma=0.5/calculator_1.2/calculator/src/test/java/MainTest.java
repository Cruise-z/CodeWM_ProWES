import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero at position 1", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+");
        });
        assertEquals("Invalid expression", exception.getMessage());
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5*(3-");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5&3");
        });
        assertEquals("Invalid character at position 1: &", exception.getMessage());
        assertEquals(0, history.size());
    }

    @Test
    void testHistoryRecording() throws Exception {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}