import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure isolation
        Main.clearHistory();
    }

    @Test
    void basicRuntimeWiring() {
        // Ensure that the main method runs without errors
        Main.main(new String[]{});
        assertTrue(true); // Placeholder assertion since no I/O or exceptions should occur
    }

    @Test
    void operatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals("14", result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void parenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals("22.5", result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void errorDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertTrue(exception.getMessage().contains("Cannot divide by zero"));
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No record of failed evaluation
    }

    @Test
    void errorInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected character at"));
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No record of failed evaluation
    }

    @Test
    void errorMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+6)*8-2)(");
        });
        assertTrue(exception.getMessage().contains("Mismatched parenthesis"));
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No record of failed evaluation
    }

    @Test
    void unaryMinusHandlingPositive() {
        BigDecimal result = Main.evaluate("+5");
        assertEquals("5", result.toPlainString());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No record of failed evaluation
    }

    @Test
    void unaryMinusHandlingNegative() {
        BigDecimal result = Main.evaluate("-5");
        assertEquals("-5", result.toPlainString());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No record of failed evaluation
    }

    @Test
    void multipleValidExpressions() {
        BigDecimal result1 = Main.evaluate("2+3*4");
        BigDecimal result2 = Main.evaluate("(2+3)*4.5");
        BigDecimal result3 = Main.evaluate("5/2");

        List<String> history = Main.getHistory();

        assertEquals("14", result1.toPlainString());
        assertEquals("22.5", result2.toPlainString());
        assertEquals("2.5", result3.toPlainString());
        assertEquals(3, history.size());

        assertTrue(history.get(0).equals("2+3*4 = 14"));
        assertTrue(history.get(1).equals("(2+3)*4.5 = 22.5"));
        assertTrue(history.get(2).equals("5/2 = 2.5"));
    }
}