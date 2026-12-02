import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        assertTrue(true, "Main.main should start without errors and return quickly");
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "2+3*4 should equal 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should match the result");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should equal 22.5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain two entries");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "History entry should match the result");
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage(), "Division by zero should throw an exception with the correct message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertEquals("Unexpected token type at position 2", exception.getMessage(), "Incomplete expression should throw an exception with the correct message");

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History should be cleared");
    }
}