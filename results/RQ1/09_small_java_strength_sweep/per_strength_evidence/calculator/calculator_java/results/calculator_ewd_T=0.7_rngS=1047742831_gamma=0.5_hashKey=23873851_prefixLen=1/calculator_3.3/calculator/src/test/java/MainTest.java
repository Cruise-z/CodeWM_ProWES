import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        Main.evaluate("3-2*1");
        Main.evaluate("5/2");

        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3-2*1 = 1", history.get(0));
        assertEquals("5/2 = 2.5", history.get(1));
    }

    @Test
    void testDeterministicDemo() {
        Main.main(new String[]{});

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("10-5");
        Main.evaluate("3*7");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-5");
        BigDecimal result = Main.evaluate("-5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5 = -5", history.get(0));

        expected = new BigDecimal("-1");
        result = Main.evaluate("1-2");
        assertEquals(expected, result);

        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("1-2 = -1", history.get(1));
    }

    @Test
    void testInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertEquals("Unexpected character at position 2", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1(2+3");
        });
        assertEquals("Mismatched parenthesis at position 2", exception.getMessage());

        history = Main.getHistory();
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}