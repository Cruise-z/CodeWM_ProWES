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
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14.0000000000), result, "2+3*4 should evaluate to 14");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should have one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should be correct");

        Main.evaluate("(2+3)*4");
        result = Main.evaluate("(2+3)*4");
        assertEquals(BigDecimal.valueOf(20.0000000000), result, "(2+3)*4 should evaluate to 20");

        history = Main.getHistory();
        assertEquals(2, history.size(), "History should have two entries");
        assertEquals("2+3*4 = 14", history.get(0), "First history entry should be correct");
        assertEquals("(2+3)*4 = 20", history.get(1), "Second history entry should be correct");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5000000000), result, "(2+3)*4.5 should evaluate to 22.5");

        result = Main.evaluate("-3.5+(4.2*3)");
        assertEquals(BigDecimal.valueOf(9.1000000000), result, "-3.5+(4.2*3) should evaluate to 9.1");

        result = Main.evaluate("(123.456+789.012)*3.333");
        assertEquals(BigDecimal.valueOf(3022.3076000000), result, "(123.456+789.012)*3.333 should evaluate to 3022.3076");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5");
        assertEquals(BigDecimal.valueOf(-5.0000000000), result, "-5 should evaluate to -5");

        result = Main.evaluate("-3+4");
        assertEquals(BigDecimal.valueOf(1.0000000000), result, "-3+4 should evaluate to 1");

        result = Main.evaluate("-3*-2");
        assertEquals(BigDecimal.valueOf(6.0000000000), result, "-3*-2 should evaluate to 6");
    }

    @Test
    public void testErrors() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*");
        });
        assertTrue(exception.getMessage().startsWith("Invalid expression:"), "Expected invalid expression message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)*");
        });
        assertTrue(exception.getMessage().startsWith("Invalid expression:"), "Expected invalid expression message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertTrue(exception.getMessage().equals("Invalid expression: Mismatched parentheses"), "Expected mismatched parentheses message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3))4");
        });
        assertTrue(exception.getMessage().equals("Invalid expression: Mismatched parentheses"), "Expected mismatched parentheses message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().equals("Invalid expression: Division by zero"), "Expected division by zero message");
    }

    @Test
    public void testEmptyExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });
        assertTrue(exception.getMessage().equals("Expression is empty"), "Expected expression is empty message");
    }
}