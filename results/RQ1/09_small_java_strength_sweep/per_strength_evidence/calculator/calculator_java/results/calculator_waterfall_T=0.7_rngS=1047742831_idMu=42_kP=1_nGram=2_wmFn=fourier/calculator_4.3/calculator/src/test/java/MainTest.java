import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testEvaluate_OperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        Assertions.assertEquals(expected, result);
        List<String> history = Main.getHistory();
        Assertions.assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        Assertions.assertEquals(expected, result);
        List<String> history = Main.getHistory();
        Assertions.assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testEvaluate_DivisionByZero() {
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        Assertions.assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        Assertions.assertEquals(0, history.size()); // History should not record failed evaluations
    }

    @Test
    void testClearHistory() {
        Main.evaluate("1+2");
        Main.evaluate("3*4");
        List<String> historyBeforeClear = Main.getHistory();
        Assertions.assertEquals(2, historyBeforeClear.size());

        Main.clearHistory();
        List<String> historyAfterClear = Main.getHistory();
        Assertions.assertEquals(0, historyAfterClear.size());
    }
}