import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main() starts and returns without I/O or side effects
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result.setScale(1, java.math.RoundingMode.HALF_UP));
        
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("abc");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History only contains successful evaluations
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-3+4");
        assertEquals(BigDecimal.ONE, result);
        
        result = Main.evaluate("5+-3");
        assertEquals(BigDecimal.valueOf(2), result);
        
        result = Main.evaluate("-(-2)");
        assertEquals(BigDecimal.valueOf(2), result);
        
        List<String> history = Main.getHistory();
        assertEquals(5, history.size());
        assertEquals("-3+4 = 1", history.get(2));
        assertEquals("5+-3 = 2", history.get(3));
        assertEquals("-(-2) = 2", history.get(4));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");

        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should be cleared");
    }
}