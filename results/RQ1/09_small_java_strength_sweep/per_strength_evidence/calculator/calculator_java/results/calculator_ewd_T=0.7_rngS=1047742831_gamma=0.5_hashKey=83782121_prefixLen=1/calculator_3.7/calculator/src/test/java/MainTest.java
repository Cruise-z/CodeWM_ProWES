import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14.0), result, "2+3*4 should evaluate to 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should have one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should be '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should evaluate to 22.5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should have two entries");
        assertEquals("2+3*4 = 14", history.get(0), "First history entry should be '2+3*4 = 14'");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "Second history entry should be '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorAndHistory() {
        try {
            Main.evaluate("1/0");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Division by zero"), "Exception should state division by zero");
        }
        try {
            Main.evaluate("abc");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Invalid character at"), "Exception should state invalid character");
        }
        try {
            Main.evaluate("(1+2");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Mismatched parentheses"), "Exception should state mismatched parentheses");
        }
        try {
            Main.evaluate("1+");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Unexpected token type"), "Exception should state unexpected token type");
        }
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should only include successful evaluations");
        assertEquals("2+3*4 = 14", history.get(0), "First history entry should remain '2+3*4 = 14'");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "Second history entry should remain '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should have two entries after main is called");
        assertEquals("2+3*4 = 14", history.get(0), "First history entry should remain '2+3*4 = 14'");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "Second history entry should remain '(2+3)*4.5 = 22.5'");
    }
}