import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clean for each test
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14).setScale(10, java.math.RoundingMode.HALF_UP).toPlainString(), result.toPlainString());

        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5).setScale(10, java.math.RoundingMode.HALF_UP).toPlainString(), result.toPlainString());

        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"), "Division by zero should throw IllegalArgumentException");

        List<String> history = Main.getHistory();
        assertFalse(history.contains("2/0 = *.*"), "Failed division should not record in history");
    }

    @Test
    public void testUnnecessaryParenthesis() {
        BigDecimal result = Main.evaluate("(3)+5");
        assertEquals(BigDecimal.valueOf(8).setScale(10, java.math.RoundingMode.HALF_UP).toPlainString(), result.toPlainString());

        List<String> history = Main.getHistory();
        assertTrue(history.contains("(3)+5 = 8"));
    }

    @Test
    public void testNegativeNumbers() {
        BigDecimal result = Main.evaluate("-3+5");
        assertEquals(BigDecimal.valueOf(2).setScale(10, java.math.RoundingMode.HALF_UP).toPlainString(), result.toPlainString());

        List<String> history = Main.getHistory();
        assertTrue(history.contains("-3+5 = 2"));

        BigDecimal result2 = Main.evaluate("-3*(-5)");
        assertEquals(BigDecimal.valueOf(15).setScale(10, java.math.RoundingMode.HALF_UP).toPlainString(), result2.toPlainString());

        List<String> history2 = Main.getHistory();
        assertTrue(history2.contains("-3*(-5) = 15"));
    }
}