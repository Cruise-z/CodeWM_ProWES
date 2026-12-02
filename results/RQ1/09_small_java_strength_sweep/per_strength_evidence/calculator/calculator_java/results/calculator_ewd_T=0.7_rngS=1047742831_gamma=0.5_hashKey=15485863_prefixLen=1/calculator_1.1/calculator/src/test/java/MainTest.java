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
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("abc"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+(3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+(3*)4"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*4)"));
    }

    @Test
    public void testHistoryRecording() throws Exception {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testClearHistory() throws Exception {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("10/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }
}