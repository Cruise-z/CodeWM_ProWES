import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void basicRuntimeWiring() {
        // Ensure that Main.main() can be called without errors
        Main.main(new String[]{});
    }

    @Test
    void operatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void parenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void errorHandlingAndDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });

        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        Exception malformedNumberException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });

        assertTrue(malformedNumberException.getMessage().contains("Malformed number"));

        Exception mismatchedParenthesesException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+5*2");
        });

        assertTrue(mismatchedParenthesesException.getMessage().contains("Mismatched parenthesis"));

        Exception unknownOperatorException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3&4");
        });

        assertTrue(unknownOperatorException.getMessage().contains("Unexpected character"));

        Exception unaryMinusException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-");
        });

        assertTrue(unaryMinusException.getMessage().contains("Unexpected operator"));

        Exception emptyExpressionException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });

        assertTrue(emptyExpressionException.getMessage().contains("Unexpected operator"));
    }
}