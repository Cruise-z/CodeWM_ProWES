import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    public void testOperatorPrecedence() {
        assertEquals("14", Main.evaluate("2+3*4").toPlainString());
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        assertEquals("22.5", Main.evaluate("(2+3)*4.5").toPlainString());
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Invalid expression: Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not contain failed evaluations
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        assertEquals(2, Main.getHistory().size());

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}