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
    public void testBasicPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testDivisionByZero() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });

        assertTrue(exception.getMessage().contains("Attempted to divide by zero"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should only record successful evaluations");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal actual = Main.evaluate("-1+2");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1+2 = -1", history.get(0));
    }
}