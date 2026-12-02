
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setup() {
        Main.clearHistory(); // Ensure history is cleared for each test
    }

    @Test
    void testEvaluate_OperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluate_DivisionByZero() {
        Executable divisionByZero = () -> Main.evaluate("1/0");
        Exception exception = assertThrows(IllegalArgumentException.class, divisionByZero);
        assertEquals("Division by zero.", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should only record successful evaluations");
    }

    @Test
    void testEvaluate_UnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5+3 = -2", history.get(0));

        BigDecimal result2 = Main.evaluate("-(-5)+3");
        assertEquals(BigDecimal.valueOf(8), result2);
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("-(-5)+3 = 8", history.get(1));
    }
}