import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {
    @BeforeEach
    public void setUp() {
        // Clear the history before each test to ensure independence
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        Assertions.assertEquals("14", result.toPlainString());
        
        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        Assertions.assertEquals("22.5", result.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("8/0");
        });
        Assertions.assertTrue(exception.getMessage().contains("Division by zero"));
        
        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+");
        });
        Assertions.assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        Assertions.assertTrue(exception.getMessage().contains("Unexpected token type"));

        List<String> history = Main.getHistory();
        Assertions.assertEquals(0, history.size()); // History should only record successful evaluations
    }

    @Test
    public void testBasicRuntimeWiring() {
        Assertions.assertTrue(Main.getHistory().isEmpty());
        
        Main.main(new String[]{});
        List<String> history = Main.getHistory();

        Assertions.assertEquals(4, history.size());
        Assertions.assertEquals("2+3*4 = 14", history.get(0));
        Assertions.assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        Assertions.assertEquals("7-3 = 4", history.get(2));
        Assertions.assertEquals("8/2 = 4", history.get(3));
        
        // Ensure history is cleared after demo for isolation of tests
        Assertions.assertTrue(Main.getHistory().isEmpty());
    }
}