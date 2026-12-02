import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clean after each test
    }

    @Test
    public void testBasicExpression() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should not contain failed evaluations");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("-1+2-3");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1+2-3 = -1", history.get(0));
    }
}