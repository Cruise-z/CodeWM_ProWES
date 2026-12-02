import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This method calls the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should only contain previous successful evaluations
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testUnrecognizedCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3&4");
        });
        assertEquals("Invalid character at position 3", exception.getMessage());
    }

    @Test
    public void testMalformedNumber() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3.4.5");
        });
        assertEquals("Malformed number at position 3", exception.getMessage());
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)*(4+");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+(3*4)))+");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        historyContains("5-3 = 2");

        result = Main.evaluate("-(-5+3)");
        assertEquals(BigDecimal.valueOf(2), result);
        historyContains("-(5-3) = 2");

        result = Main.evaluate("(2+3*-5)");
        assertEquals(BigDecimal.valueOf(-13), result);
        historyContains("2+3*-5 = -13");

        result = Main.evaluate("(2+-5*3)");
        assertEquals(BigDecimal.valueOf(-13), result);
        historyContains("2+-5*3 = -13");
    }

    private void historyContains(String expectedEntry) {
        List<String> history = Main.getHistory();
        assertTrue(history.stream().anyMatch(entry -> entry.equals(expectedEntry)));
    }
}