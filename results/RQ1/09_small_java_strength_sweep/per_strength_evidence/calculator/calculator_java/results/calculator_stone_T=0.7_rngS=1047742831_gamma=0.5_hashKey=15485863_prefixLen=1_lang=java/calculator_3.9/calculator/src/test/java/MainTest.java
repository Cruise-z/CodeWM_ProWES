import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clean for each test
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14.0), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only contain successful evaluations

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2++3"));

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(3+5"));
    }

    @Test
    public void testMainBootstrap() {
        Main.main(new String[]{}); // This should not throw exceptions and run a demo
        List<String> history = Main.getHistory();

        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertTrue(history.contains("7-3/2 = 5.5"));
    }
}