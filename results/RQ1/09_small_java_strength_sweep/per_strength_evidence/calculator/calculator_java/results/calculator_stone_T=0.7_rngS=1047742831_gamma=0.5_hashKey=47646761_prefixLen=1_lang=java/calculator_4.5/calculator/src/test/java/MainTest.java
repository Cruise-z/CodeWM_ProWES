import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class MainTest {

    @Test
    public void testMainDeterministicDemo() {
        // This test checks that Main.main does not throw any exceptions during its execution.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14).toPlainString(), result.toPlainString());
        List<String> expectedHistory = Arrays.asList("2+3*4 = 14");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5).toPlainString(), result.toPlainString());
        List<String> expectedHistory = Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    public void testDivideByZeroError() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> expectedHistory = Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    public void testHistoryClearing() {
        Main.clearHistory();
        assertEquals(Arrays.asList(), Main.getHistory());
    }
}