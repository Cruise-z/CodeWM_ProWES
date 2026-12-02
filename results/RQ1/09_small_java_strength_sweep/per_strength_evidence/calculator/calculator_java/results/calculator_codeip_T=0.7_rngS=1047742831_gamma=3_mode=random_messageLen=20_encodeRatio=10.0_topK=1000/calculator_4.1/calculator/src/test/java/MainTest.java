
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String SUCCESSFUL_EVALUATION_1 = "2+3*4";
    private static final String SUCCESSFUL_EVALUATION_2 = "(2+3)*4.5";
    private static final String UNARY_MINUS_EXPRESSION = "-5+3";
    private static final String DIVISION_BY_ZERO_EXPRESSION = "3/0";

    private static final BigDecimal EXPECTED_RESULT_1 = new BigDecimal("14");
    private static final BigDecimal EXPECTED_RESULT_2 = new BigDecimal("22.5");
    private static final BigDecimal EXPECTED_RESULT_3 = new BigDecimal("-2");

    private static final String HISTORY_ENTRY_1 = SUCCESSFUL_EVALUATION_1 + " = " + EXPECTED_RESULT_1.toPlainString();
    private static final String HISTORY_ENTRY_2 = SUCCESSFUL_EVALUATION_2 + " = " + EXPECTED_RESULT_2.toPlainString();
    private static final String HISTORY_ENTRY_3 = UNARY_MINUS_EXPRESSION + " = " + EXPECTED_RESULT_3.toPlainString();

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure each test has a clean history
    }

    @Test
    void testEvaluateWithOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate(SUCCESSFUL_EVALUATION_1);
        assertEquals(EXPECTED_RESULT_1, result, "Expected result of '2+3*4' should be '14'.");

        List<String> history = Main.getHistory();
        assertEquals(List.of(HISTORY_ENTRY_1), history, "Expected one history entry for expression: '" + SUCCESSFUL_EVALUATION_1 + "'.");
    }

    @Test
    void testEvaluateWithParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate(SUCCESSFUL_EVALUATION_2);
        assertEquals(EXPECTED_RESULT_2, result, "Expected result of '(2+3)*4.5' should be '22.5'.");

        List<String> history = Main.getHistory();
        assertEquals(List.of(HISTORY_ENTRY_2), history, "Expected one history entry for expression: '" + SUCCESSFUL_EVALUATION_2 + "'.");
    }

    @Test
    void testEvaluateWithUnaryMinus() throws Exception {
        BigDecimal result = Main.evaluate(UNARY_MINUS_EXPRESSION);
        assertEquals(EXPECTED_RESULT_3, result, "Expected result of '-5+3' should be '-2'.");

        List<String> history = Main.getHistory();
        assertEquals(List.of(HISTORY_ENTRY_3), history, "Expected one history entry for expression: '" + UNARY_MINUS_EXPRESSION + "'.");
    }

    @Test
    void testEvaluateWithErrorHandlingDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate(DIVISION_BY_ZERO_EXPRESSION);
        }, "Expected an IllegalArgumentException to be thrown for division by zero.");

        // Ensure that history is only for successful evaluations
        assertTrue(Main.getHistory().isEmpty(), "Expected the history to remain empty after an erroneous division by zero.");
    }
}