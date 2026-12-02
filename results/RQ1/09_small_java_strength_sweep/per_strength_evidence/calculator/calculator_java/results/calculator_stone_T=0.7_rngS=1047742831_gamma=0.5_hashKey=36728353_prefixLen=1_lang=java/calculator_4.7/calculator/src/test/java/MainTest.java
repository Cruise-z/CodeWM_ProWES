import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure clean history before each test
    }

    @Test
    public void testPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorReporting() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });

        String expectedMessage = "5/0: Division by zero at position 3";
        assertEquals(expectedMessage, exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // Error case, history shouldn't contain the erroneous expression
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3*-(4-5)");
        assertEquals(new BigDecimal("-1"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2+3*-(4-5) = -1", history.get(0));
    }
}