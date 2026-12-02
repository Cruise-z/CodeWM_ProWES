import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class MainTest {

    @Test
    public void testMainDeterministicDemo() {
        // The main method should execute without exceptions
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
        assertEquals("Division by Zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched Parentheses, at position: 9", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4))");
        });
        assertEquals("Mismatched Parentheses, at position: 9", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3*4");
        });
        assertEquals("Invalid Token Type: null, at position: 2", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });
        assertEquals("Expression has no valid numbers.", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("*3+2");
        });
        assertEquals("Missing value, at position: 0", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-2*-3*4");
        });
        assertEquals("Malformed Expressions: missing operand(s)", exception.getMessage());

        List<String> expectedHistory = Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    public void testHistoryFunctionality() {
        try {
            Main.clearHistory();

            Main.evaluate("1+2");
            Main.evaluate("(3+4)*5");
            Main.clearHistory();

            assertTrue(Main.getHistory().isEmpty());

            Main.evaluate("10/5");
        } catch (IllegalArgumentException ignored) {}

        List<String> expectedHistory = List.of("10/5 = 2");
        assertEquals(expectedHistory, Main.getHistory());
    }
}