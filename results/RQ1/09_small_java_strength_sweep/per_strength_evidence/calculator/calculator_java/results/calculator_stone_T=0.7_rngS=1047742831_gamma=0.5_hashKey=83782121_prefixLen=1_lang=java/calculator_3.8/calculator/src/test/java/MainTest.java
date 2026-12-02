import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "2+3*4 should equal 14");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should have one record");
        assertEquals("2+3*4 = 14", history.get(0), "History record should be correct");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should equal 22.5");

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should have two records");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "History record should be correct");
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"), "Exception should contain 'Division by zero'");

        Main.evaluate("5+5");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size(), "History should have three records");
        assertEquals("5+5 = 10", history.get(2), "History record should be correct");

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History should be cleared");
    }
}