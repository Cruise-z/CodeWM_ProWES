import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.math.BigDecimal;

class MainTest {
    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Call main to ensure it starts and returns without I/O or side effects
        assertTrue(Main.getHistory().isEmpty(), "History should remain empty after main call without actual evaluations");
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = BigDecimal.valueOf(14);
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result, "2+3*4 should evaluate to 14");
        assertHistoryContains("2+3*4", expected);
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = BigDecimal.valueOf(22.5);
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result, "(2+3)*4.5 should evaluate to 22.5");
        assertHistoryContains("(2+3)*4.5", expected);
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0"); // Division by zero should throw an exception
        });
        assertEquals("Division by zero", exception.getMessage());
        assertFalse(Main.getHistory().contains("1/0 = NaN"), "History should not contain failed evaluations");
        
        Main.evaluate("3+4");
        assertHistoryContains("3+4", BigDecimal.valueOf(7));
        Main.evaluate("(5-2)*3");
        assertHistoryContains("(5-2)*3", BigDecimal.valueOf(9));
    }

    private void assertHistoryContains(String expr, BigDecimal result) {
        String expectedResult = expr + " = " + result.toPlainString();
        assertTrue(Main.getHistory().contains(expectedResult), "History should contain " + expectedResult);
    }
}