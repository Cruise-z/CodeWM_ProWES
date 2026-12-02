import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() starts and returns without errors.
        Main.main(new String[]{});
        // Since the main method just evaluates some fixed expressions, we don't need to check history here.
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
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Check that the failed operation was not added to history.
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        // Check for invalid character error.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Invalid character at position 2"));

        // Check for malformed number error.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3a");
        });
        assertTrue(exception.getMessage().contains("Malformed number at position 3"));

        // Check for mismatched parentheses error.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        // Check for unexpected token type error.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3 4");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        Main.evaluate("10-2");

        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+10");
        assertEquals(new BigDecimal("5"), result);

        historyCheckHelper("-5+10 = 5", 3); // Adding offset for previous tests

        result = Main.evaluate("10--5");
        assertEquals(new BigDecimal("15"), result);

        historyCheckHelper("10--5 = 15", 4); // Adding offset for previous tests

        result = Main.evaluate("-(2+3)");
        assertEquals(new BigDecimal("-5"), result);

        historyCheckHelper("-(2+3) = -5", 5); // Adding offset for previous tests
    }

    private void historyCheckHelper(String expectedEntry, int expectedIndex) {
        List<String> history = Main.getHistory();
        assertEquals(expectedEntry, history.get(expectedIndex));
    }
}