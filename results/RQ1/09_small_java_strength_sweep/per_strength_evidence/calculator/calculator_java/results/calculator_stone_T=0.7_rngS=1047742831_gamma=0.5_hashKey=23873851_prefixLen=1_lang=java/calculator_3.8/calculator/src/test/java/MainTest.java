import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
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
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero at position 2", exception.getMessage());

        List<String> history = Main.getHistory();
        // Division by zero should not add to history
        assertEquals(2, history.size());

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Malformed number test
        Exception malformedNumberException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5.5.5");
        });
        assertEquals("Malformed number at position 3", malformedNumberException.getMessage());

        // Mismatched parenthesis test
        Exception mismatchedParenthesisException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(5+5");
        });
        assertEquals("Mismatched parenthesis", mismatchedParenthesisException.getMessage());

        // Unexpected character test
        Exception unexpectedCharacterException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5$5");
        });
        assertEquals("Unexpected character at position 1", unexpectedCharacterException.getMessage());

        // Malformed expression test
        Exception malformedExpressionException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+");
        });
        assertEquals("Unexpected operator", malformedExpressionException.getMessage());

        history = Main.getHistory();
        // Errors should not add to history
        assertEquals(0, history.size());
    }

    @Test
    public void testDeterministicDemo() {
        // This tests that Main.main() executes without errors and leaves history empty after clearHistory()
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        // Assuming the main method adds "2+3*4", "(2+3)*4.5" and fails to add "5/0"
        assertEquals(2, history.size());

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Verify no side effects left
        Main.evaluate("1+1");
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("1+1 = 2", history.get(0));
    }
}