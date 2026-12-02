import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This method calls the runtime entry point to ensure it runs without errors
        Main.main(new String[]{});
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14.0), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14.0", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14.0", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3/");
        });
        assertEquals("Malformed expression: insufficient operands for operation at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3");
        });
        assertEquals("Mismatched Parentheses: missing right parenthesis", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4))");
        });
        assertEquals("Mismatched Parentheses: missing left parenthesis", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*abc");
        });
        assertEquals("Malformed number: abc", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*5+");
        });
        assertEquals("Malformed expression: insufficient operands for operation at position 6", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("*3+2");
        });
        assertEquals("Malformed expression: insufficient operands for operation at position 0", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*5+@");
        });
        assertEquals("Invalid character at position 6: @", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14.0", history.get(0)); // From previous tests
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous tests
    }

    @Test
    public void testHistoryFunctionality() {
        assertEquals(0, Main.getHistory().size(), "History should be empty initially");

        Main.evaluate("10+20");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should have one entry after one evaluation");
        assertEquals("10+20 = 30.0", history.get(0));

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size(), "History should be empty after clearHistory is called");
    }
}