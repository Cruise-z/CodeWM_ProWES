import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testMainDemo() {
        // Call the main method and ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test expression with operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression with parentheses and decimals
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluateDivisionByZero() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        // Check that the exception message is clear and meaningful
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));
        // Check that the history was not updated because of the error
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testEvaluateUnaryMinus() {
        // Test expression with unary minus
        BigDecimal result = Main.evaluate("-5+10");
        assertEquals(BigDecimal.valueOf(5), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5+10 = 5", history.get(0));
    }

    @Test
    void testEvaluateMalformedExpression() {
        // Test malformed expression
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++4");
        });
        // Check that the exception message is clear and meaningful
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid character '+')"));

        // Check that the history was not updated because of the error
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}