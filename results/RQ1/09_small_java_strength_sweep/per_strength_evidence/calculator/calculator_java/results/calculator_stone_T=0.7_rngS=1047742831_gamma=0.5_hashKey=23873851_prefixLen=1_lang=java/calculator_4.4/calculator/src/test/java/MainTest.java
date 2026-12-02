import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory();  // Clear history before each test
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3*(2+"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());  // No successful evaluations, history remains empty
    }

    @Test
    void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2*2");
        
        List<String> initialHistory = Main.getHistory();
        assertEquals(2, initialHistory.size());

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertEquals(0, clearedHistory.size());  // History is cleared
    }

    @Test
    void testUnmatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(1+2)+3)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("((1+2)+3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1+(2+2*4)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1-((2+2*4))+(3+2)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1-((2+2*4)+(3+2)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(1-((2+2*4)+(3+2)))4"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());  // No successful evaluations, history remains empty
    }

    @Test
    void testInvalidCharacter() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1+2$a"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("@1+2*3$4/5"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("$"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("^"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("&"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("%"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());  // No successful evaluations, history remains empty
    }

    @Test
    void testEmptyExpression() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(""));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("   "));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("       "));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());  // No successful evaluations, history remains empty
    }

    @Test
    void testMultipleOperationsWithUnaryMinuses() {
        BigDecimal expected = new BigDecimal("-11");
        BigDecimal result = Main.evaluate("-1+-2+-3*-4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1+-2+-3*-4 = -11", history.get(0));
    }

    @Test
    void testMultipleOperationsWithMixedUnaryMinuses() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("-1-(-1)");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1-(-1) = -1", history.get(0));
    }

    @Test
    void testSimpleAddition() {
        BigDecimal expected = new BigDecimal("5");
        BigDecimal result = Main.evaluate("1+4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("1+4 = 5", history.get(0));
    }

    @Test
    void testSimpleSubtraction() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("1-2");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("1-2 = -1", history.get(0));
    }

    @Test
    void testSimpleMultiplication() {
        BigDecimal expected = new BigDecimal("6");
        BigDecimal result = Main.evaluate("3*2");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3*2 = 6", history.get(0));
    }

    @Test
    void testSimpleDivision() {
        BigDecimal expected = new BigDecimal("0.6666666667");
        BigDecimal result = Main.evaluate("5/7.5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("5/7.5 = 0.6666666667", history.get(0));
    }
}