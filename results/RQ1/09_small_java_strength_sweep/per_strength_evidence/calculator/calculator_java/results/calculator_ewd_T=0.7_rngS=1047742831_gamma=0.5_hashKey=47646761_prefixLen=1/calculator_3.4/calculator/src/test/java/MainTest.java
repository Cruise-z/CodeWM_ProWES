
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setUp() {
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
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testEvaluate_MalformedExpression() {
        Executable malformedExpression = () -> Main.evaluate("1 + -");
        Exception exception = assertThrows(IllegalArgumentException.class, malformedExpression);
        assertEquals("Invalid operator at position 5", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testHistory_ClearHistory() {
        Main.evaluate("5+5");
        List<String> initialHistory = Main.getHistory();
        assertEquals(1, initialHistory.size());
        assertEquals("5+5 = 10", initialHistory.get(0));

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertEquals(0, clearedHistory.size());
    }
}