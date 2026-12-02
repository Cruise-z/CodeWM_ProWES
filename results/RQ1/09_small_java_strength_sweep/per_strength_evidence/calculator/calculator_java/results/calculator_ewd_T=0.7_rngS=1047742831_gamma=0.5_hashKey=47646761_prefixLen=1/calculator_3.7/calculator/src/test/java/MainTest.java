
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    void setup() {
        Main.clearHistory(); // Ensure the history is cleared before each test
    }

    @Test
    void testEvaluate_OperatorPrecedence() {
        // Test case: 2+3*4
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        // Test case: (2+3)*4.5
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result.setScale(10));

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluate_ErrorHandling_DivisionByZero() {
        // Test case: Division by zero should throw an exception
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() throws Throwable {
                Main.evaluate("1/0");
            }
        }, "Division by zero.");

        // Verify history is unchanged
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testEvaluate_UnaryMinus() {
        // Test case: -5 + 3
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5+3 = -2", history.get(0));

        // Test case: -(5 + 3)
        result = Main.evaluate("-(5+3)");
        assertEquals(BigDecimal.valueOf(-8), result);

        // Verify history
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("-(5+3) = -8", history.get(1));
    }
}