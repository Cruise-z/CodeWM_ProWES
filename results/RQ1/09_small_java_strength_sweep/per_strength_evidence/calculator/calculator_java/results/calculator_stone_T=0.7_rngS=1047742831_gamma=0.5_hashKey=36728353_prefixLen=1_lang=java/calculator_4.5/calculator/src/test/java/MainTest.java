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
            Main.evaluate("5/0");
        });

        assertTrue(exception.getMessage().contains("Division by zero at position"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+");
        });

        assertTrue(exception.getMessage().contains("Unexpected character at position"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+4");
        });

        assertTrue(exception.getMessage().contains("Mismatched parenthesis"));

        exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate("3.4.5");
        });

        assertTrue(exception.getMessage().contains("Multiple decimal points"));

        exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate("3.a");
        });

        assertTrue(exception.getMessage().contains("Unrecognized character 'a'"));
    }
}