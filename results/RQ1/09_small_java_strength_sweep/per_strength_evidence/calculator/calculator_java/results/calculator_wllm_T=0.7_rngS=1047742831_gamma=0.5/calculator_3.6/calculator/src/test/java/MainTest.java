
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    public void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expectedResult = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expectedResult = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        // Testing division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"));
        // Testing invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5&3"));
        // Testing mismatched parentheses
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(5+3"));
        // Testing mismatched parentheses (other way)
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5+3)"));
        // Testing unary minus with no operand
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("-"));
        // Testing malformed number
        assertThrows(NumberFormatException.class, () -> Main.evaluate("."));
        // Testing unexpected token
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5+++"));
        // Testing unexpected end
        assertThrows(NumberFormatException.class, () -> Main.evaluate("."));
        // Testing empty expression
        assertThrows(NumberFormatException.class, () -> Main.evaluate(""));
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("5+5");
        Main.evaluate("3-3");
        List<String> expectedHistory = List.of("5+5 = 10", "3-3 = 0");
        List<String> actualHistory = Main.getHistory();
        assertEquals(expectedHistory, actualHistory);

        // Clear history and check it's empty
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}