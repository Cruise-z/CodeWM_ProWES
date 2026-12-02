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
    public void testOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5("));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only contain successful evaluations
    }

    @Test
    public void testClearHistory() throws Exception {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        assertEquals(2, Main.getHistory().size());

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }

    @Test
    public void testMainBootstrap() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertTrue(history.contains("10/3 = 3.3333333333"));
    }
}