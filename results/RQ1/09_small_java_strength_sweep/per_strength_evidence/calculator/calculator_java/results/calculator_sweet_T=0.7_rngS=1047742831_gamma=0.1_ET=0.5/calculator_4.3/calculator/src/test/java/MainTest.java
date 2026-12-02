import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test to ensure determinism
    }

    @Test
    public void testBasicArithmeticOperations() {
        // Test simple addition
        assertEquals(BigDecimal.valueOf(7), Main.evaluate("3+4"));
        // Test simple subtraction
        assertEquals(BigDecimal.valueOf(6), Main.evaluate("9-3"));
        // Test simple multiplication
        assertEquals(BigDecimal.valueOf(15), Main.evaluate("3*5"));
        // Test simple division
        assertEquals(BigDecimal.valueOf(2), Main.evaluate("6/3"));
    }

    @Test
    public void testOperatorPrecedence() {
        // Operator precedence: multiplication before addition
        assertEquals(BigDecimal.valueOf(14), Main.evaluate("2+3*4"));
        // Operator precedence: multiplication before subtraction
        assertEquals(BigDecimal.valueOf(2), Main.evaluate("3-3*1"));
        // Operator precedence: division before addition
        assertEquals(BigDecimal.valueOf(6.5), Main.evaluate("3+11/2"));
        // Operator precedence: division before subtraction
        assertEquals(BigDecimal.valueOf(6.5), Main.evaluate("3-(-11/2)"));
    }

    @Test
    public void testParenthesesHandling() {
        // Parentheses change the order of operations: addition before multiplication
        assertEquals(BigDecimal.valueOf(22.5), Main.evaluate("(2+3)*4.5"));
        // Nested parentheses: multiplication inside addition
        assertEquals(BigDecimal.valueOf(6), Main.evaluate("3+(1*(5-3))"));
        // Parentheses change the order of operations: multiplication before division
        assertEquals(BigDecimal.valueOf(6), Main.evaluate("(4*3)/2"));
    }

    @Test
    public void testDecimalHandling() {
        // Simple decimal calculation
        assertEquals(BigDecimal.valueOf(6.75), Main.evaluate("3+3.75"));
        // Decimal in division
        assertEquals(BigDecimal.valueOf(6.75), Main.evaluate("31.5/4.6666666667"));
        // Decimal in multiplication
        assertEquals(BigDecimal.valueOf(6.75), Main.evaluate("3*2.25"));
    }

    @Test
    public void testUnaryMinusHandling() {
        // Unary minus before a number
        assertEquals(BigDecimal.valueOf(-7), Main.evaluate("-7"));
        // Unary minus before an expression
        assertEquals(BigDecimal.valueOf(6), Main.evaluate("3-(-3)"));
        // Unary minus before a negative number
        assertEquals(BigDecimal.valueOf(7), Main.evaluate("-(-7)"));
    }

    @Test
    public void testErrorHandling() {
        // Division by zero should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3/(3-3)"), "Division by zero should be illegal");

        // Invalid character should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3&5"), "Invalid character should be illegal");

        // Malformed number should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3++"), "Malformed number should be illegal");

        // Mismatched parentheses should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(3+5"), "Mismatched parentheses should be illegal");
    }

    @Test
    public void testHistoryRecording() {
        // Evaluate simple expressions
        Main.evaluate("3+4");
        Main.evaluate("3-3");
        Main.evaluate("3*5");
        Main.evaluate("6/3");

        // Verify history contains the correct entries
        List<String> expectedHistory = List.of(
            "3+4 = 7",
            "3-3 = 0",
            "3*5 = 15",
            "6/3 = 2"
        );

        List<String> actualHistory = Main.getHistory();
        assertEquals(expectedHistory, actualHistory, "History entries should match expected");

        // Clear history and verify it is empty
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after clearing");
    }
}