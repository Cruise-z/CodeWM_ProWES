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
        Main.clearHistory(); // Ensure history is clean before each test
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "2+3*4 should equal 14");

        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"), "History should contain '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should equal 22.5");

        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History should contain '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorReporting() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*(");
        }, "Mismatched parenthesis should throw IllegalArgumentException");

        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        }, "Invalid expression should throw IllegalArgumentException");

        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        }, "Division by zero should throw IllegalArgumentException");
        
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty due to errors");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(BigDecimal.valueOf(1), result, "-2+3 should equal 1");

        result = Main.evaluate("(3-5)*-2");
        assertEquals(BigDecimal.valueOf(4), result, "(3-5)*-2 should equal 4");

        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"), "History should contain '-2+3 = 1'");
        assertTrue(history.contains("(3-5)*-2 = 4"), "History should contain '(3-5)*-2 = 4'");
    }
}