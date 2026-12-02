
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
    void testEvaluateOperatorPrecedence() {
        assertEquals(BigDecimal.valueOf(14L), Main.evaluate("2+3*4"));
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        assertEquals(BigDecimal.valueOf(22.5), Main.evaluate("(2+3)*4.5"));
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluateUnaryMinus() {
        assertEquals(BigDecimal.valueOf(-3L), Main.evaluate("-3"));
        assertEquals(BigDecimal.valueOf(7L), Main.evaluate("-(-3+4)"));
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("-3 = -3", history.get(0));
        assertEquals("-(-3+4) = 7", history.get(1));
    }

    @Test
    void testDivideByZero() {
        Executable executable = () -> Main.evaluate("1/0");
        Exception exception = assertThrows(IllegalArgumentException.class, executable);
        assertEquals("Division by zero.", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be empty as the operation was invalid
    }

    @Test
    void testMismatchedParentheses() {
        Executable executable1 = () -> Main.evaluate("(2+3*4");
        Exception exception1 = assertThrows(IllegalArgumentException.class, executable1);
        assertEquals("Mismatched parentheses.", exception1.getMessage());

        Executable executable2 = () -> Main.evaluate("(2+3*4))");
        Exception exception2 = assertThrows(IllegalArgumentException.class, executable2);
        assertEquals("Mismatched parentheses.", exception2.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be empty as the operations were invalid
    }
}