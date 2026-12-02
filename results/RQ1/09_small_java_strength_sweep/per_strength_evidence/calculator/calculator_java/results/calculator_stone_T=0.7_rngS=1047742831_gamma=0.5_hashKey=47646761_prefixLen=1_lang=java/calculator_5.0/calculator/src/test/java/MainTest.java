import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class MainTest {

    @Test
    public void testMainDeterministicDemo() {
        // The main method should execute without errors
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14L), result);
        List<String> expectedHistory = Arrays.asList("2+3*4 = 14");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5, 10).setScale(10, java.math.RoundingMode.HALF_UP), result.setScale(10, java.math.RoundingMode.HALF_UP));
        List<String> expectedHistory = Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    public void testEvaluationErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)4");
        });
        assertEquals("Invalid operator ' ' at position 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)+*4");
        });
        assertEquals("Invalid operator '*' at position 6", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)++");
        });
        assertEquals("Invalid operator '+' at position 6", exception.getMessage());

        exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate("(2+3)+.");
        });
        assertEquals("Unmatched decimal point", exception.getMessage());

        List<String> expectedHistory = Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    public void testHistoryFunctionality() {
        assertEquals(Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5"), Main.getHistory());
        Main.clearHistory();
        assertEquals(Arrays.asList(), Main.getHistory());
    }
}