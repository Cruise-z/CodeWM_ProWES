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
        assertEquals(new BigDecimal("14"), result);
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
    void errorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero is not allowed"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+(2*3)(");
        });
        assertTrue(exception.getMessage().contains("Mismatched parenthesis"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected character"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        BigDecimal validResult = Main.evaluate("10/2");
        assertEquals(new BigDecimal("5"), validResult);
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("10/2 = 5", history.get(0));
    }
}