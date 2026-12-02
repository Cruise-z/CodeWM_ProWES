import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private final String TEST_HISTORY_1 = "2 + 3 * 4 = 14";
    private final String TEST_HISTORY_2 = "(2 + 3) * 4.5 = 22.5";

    private final BigDecimal expectedResult1 = new BigDecimal("14");
    private final BigDecimal expectedResult2 = new BigDecimal("22.5");

    private final String invalidExpressionDivisionByZero = "5 / 0";
    private final String invalidExpressionMismatchedParentheses = "(2 + 3";
    private final String invalidExpressionInvalidCharacters = "2 + @";

    private final String expectedHistoryAfterDivisionByZeroAttempt = TEST_HISTORY_1;
    private final String expectedHistoryAfterMismatchedParenthesesAttempt = TEST_HISTORY_1;
    private final String expectedHistoryAfterInvalidCharactersAttempt = TEST_HISTORY_1;

    private final String expectedDivisionByZeroErrorMessage = "Cannot divide by zero";
    private final String expectedMismatchedParenthesesErrorMessage = "Mismatched parentheses at position 6";
    private final String expectedInvalidCharactersErrorMessage = "Unexpected character at 4";

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure a fresh state before each test
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(expectedResult1, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals(TEST_HISTORY_1, history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(expectedResult2, result);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals(TEST_HISTORY_1, history.get(0)); // From previous test
        assertEquals(TEST_HISTORY_2, history.get(1));
    }

    @Test
    void testErrorReportingDivisionByZero() {
        Exception exception = assertThrows(
                ArithmeticException.class,
                () -> Main.evaluate(invalidExpressionDivisionByZero));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // From previous tests
        assertEquals(expectedDivisionByZeroErrorMessage, exception.getMessage());
        assertEquals(expectedHistoryAfterDivisionByZeroAttempt, history.get(history.size() - 1));
    }

    @Test
    void testErrorReportingMismatchedParentheses() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.evaluate(invalidExpressionMismatchedParentheses));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // From previous tests
        assertEquals(expectedMismatchedParenthesesErrorMessage, exception.getMessage());
        assertEquals(expectedHistoryAfterMismatchedParenthesesAttempt, history.get(history.size() - 1));
    }

    @Test
    void testErrorReportingInvalidCharacters() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.evaluate(invalidExpressionInvalidCharacters));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // From previous tests
        assertEquals(expectedInvalidCharactersErrorMessage, exception.getMessage());
        assertEquals(expectedHistoryAfterInvalidCharactersAttempt, history.get(history.size() - 1));
    }
}