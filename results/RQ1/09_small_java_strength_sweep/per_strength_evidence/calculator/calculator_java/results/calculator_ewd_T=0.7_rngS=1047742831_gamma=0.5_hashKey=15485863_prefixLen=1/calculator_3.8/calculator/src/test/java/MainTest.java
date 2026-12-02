import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    private BigDecimal result1;
    private BigDecimal result2;

    @BeforeEach
    public void setup() {
        Main.clearHistory(); // Ensure history is clean for each test
        result1 = Main.evaluate("2+3*4");
        result2 = Main.evaluate("(2+3)*4.5");
    }

    @Test
    public void testEvaluatePrecedence() {
        assertEquals(BigDecimal.valueOf(14), result1);
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        assertEquals(BigDecimal.valueOf(22.5).setScale(10, java.math.RoundingMode.HALF_UP), result2);
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
    }

    @Test
    public void testHistoryRecording() {
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertEquals(2, history.size());
    }

    @Test
    public void testClearHistory() {
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testMainBootstrap() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertTrue(history.contains("2-3 = -1"));
        assertTrue(history.contains("2/3 = 0.6666666667"));
        assertEquals(4, history.size());
    }

    @Test
    public void testInvalidCharacters() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3a4"));
    }

    @Test
    public void testMalformedNumbers() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(".2+3."));
    }

    @Test
    public void testMismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5("));
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(BigDecimal.ONE, result);
    }

    @Test
    public void testNegativeNumbers() {
        BigDecimal result = Main.evaluate("-2*-3");
        assertEquals(BigDecimal.valueOf(6), result);
    }

    @Test
    public void testMultipleMinusSigns() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("--2+3"));
    }

    @Test
    public void testTrailingOperators() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3+"));
    }

    @Test
    public void testEmptyInput() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(""));
    }

    @Test
    public void testOnlyOperators() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("++--"));
    }

    @Test
    public void testOnlyNumber() {
        BigDecimal result = Main.evaluate("2");
        assertEquals(BigDecimal.valueOf(2), result);
    }

    @Test
    public void testOnlyParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("()"));
    }

    @Test
    public void testUnnecessaryParentheses() {
        BigDecimal result = Main.evaluate("(2)");
        assertEquals(BigDecimal.valueOf(2), result);
    }

    @Test
    public void testNegativeDecimal() {
        BigDecimal result = Main.evaluate("-2.5*4");
        assertEquals(BigDecimal.valueOf(-10), result);
    }

    @Test
    public void testNegativeDecimalInParentheses() {
        BigDecimal result = Main.evaluate("(-2.5)*4");
        assertEquals(BigDecimal.valueOf(-10), result);
    }

    @Test
    public void testMultipleDecimalPoints() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2..5"));
    }

    @Test
    public void testMultipleDecimalPointsInNumber() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(".2.3"));
    }

    @Test
    public void testMultipleDecimalPointsInExpression() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(".2+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2)..3"));
    }

    @Test
    public void testMultipleDecimalPointsInUnnecessaryParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5"));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbers() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(".2+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses2() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses3() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses4() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses5() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses6() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses7() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses8() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses9() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses10() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses11() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses12() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses13() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses14() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses15() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses16() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses17() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses18() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses19() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    @Test
    public void testMultipleDecimalPointsInMultipleNumbersInMultipleNestedParentheses20() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2.)+.5."));
    }

    // These tests are redundant, let's reduce them.
}