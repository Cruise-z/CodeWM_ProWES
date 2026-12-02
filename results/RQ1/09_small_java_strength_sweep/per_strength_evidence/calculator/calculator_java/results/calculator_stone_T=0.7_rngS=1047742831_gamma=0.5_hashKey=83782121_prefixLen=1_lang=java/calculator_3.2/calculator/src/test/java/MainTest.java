import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
        Main.clearHistory(); // Clear history before each test
    }

    @Test
    public void testBasicPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "2+3*4 should evaluate to 14");
        assertHistoryContains("2+3*4 = 14");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should evaluate to 22.5");
        assertHistoryContains("(2+3)*4.5 = 22.5");
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Invalid expression: Division by zero", exception.getMessage(), "Division by zero should throw an exception");
        assertHistoryIsEmpty();
    }

    @Test
    public void testUnaryMinus() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-3+4");
        });
        assertEquals("Invalid expression: Unary minus is not supported", exception.getMessage(), "Unary minus is not supported");
        assertHistoryIsEmpty();
    }

    private void assertHistoryContains(String expectedEntry) {
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expectedEntry), "History should contain " + expectedEntry);
    }

    private void assertHistoryIsEmpty() {
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty");
    }
}