import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Smoke test to ensure Main.main runs without throwing exceptions
        Main.main(new String[]{});
        // Since Main.main does not produce any output or side effects, we just verify it completes successfully
    }

    @Test
    public void testRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
        assertEquals(renderExpectedAsciiMatrix(), Main.renderAscii(matrix));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit
        matrix[8][8] = !matrix[8][8];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter a finder pattern cell
        matrix[0][0] = !matrix[0][0];
        
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    private String renderExpectedAsciiMatrix() {
        return "####################.#\n" +
               "#..............#....#\n" +
               "#.#....###....###...#\n" +
               "#.#....#............#\n" +
               "#.#....###....#####.#\n" +
               "#.#..................#\n" +
               "####################.#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n" +
               ".....................#\n";
    }
}