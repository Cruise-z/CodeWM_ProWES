import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testEvaluate_OperatorPrecedence() {
        // Given an expression with operator precedence
        String expression = "2+3*4";
        // When evaluated
        BigDecimal result = Main.evaluate(expression);
        // Then the result should be correct
        assertEquals(new BigDecimal("14"), result);
        // And history should contain the expression and result
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        // Given an expression with parentheses and decimals
        String expression = "(2+3)*4.5";
        // When evaluated
        BigDecimal result = Main.evaluate(expression);
        // Then the result should be correct
        assertEquals(new BigDecimal("22.5"), result);
        // And history should contain the expression and result
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluate_DivisionByZero() {
        // Given an expression with division by zero
        String expression = "5/0";
        // When evaluated
        // Then an IllegalArgumentException should be thrown
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression));
        // And history should remain empty
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testEvaluate_ErrorReporting() {
        // Given an invalid expression with an invalid character
        String expression = "5&3";
        // When evaluated
        // Then an IllegalArgumentException should be thrown
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression));
        // And history should remain empty
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Given an invalid expression with mismatched parentheses
        String expression2 = "(5+3)";
        // When evaluated
        // Then no exception should be thrown
        Main.evaluate(expression2);
        // And history should contain the expression and result
        List<String> history2 = Main.getHistory();
        assertEquals(1, history2.size());
        assertEquals("(5+3) = 8", history2.get(0));

        // Given an invalid expression with mismatched parentheses
        String expression3 = "(5+3";
        // When evaluated
        // Then an IllegalArgumentException should be thrown
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression3));
        // And history should remain unchanged
        List<String> history3 = Main.getHistory();
        assertEquals(1, history3.size());
        assertEquals("(5+3) = 8", history3.get(0));
    }
}