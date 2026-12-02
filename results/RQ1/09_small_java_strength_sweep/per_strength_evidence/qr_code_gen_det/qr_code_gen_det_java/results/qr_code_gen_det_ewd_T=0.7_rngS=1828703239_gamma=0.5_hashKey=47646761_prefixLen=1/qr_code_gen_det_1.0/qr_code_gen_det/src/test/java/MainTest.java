import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments; ensure it runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testEncodeToMatrixAndDetectPayloadRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        String expectedRendering = 
            "###################....\n" +
            "#.....#.....#.....#...\n" +
            "#.....#.....#.....#...\n" +
            "#.....#.....#.....#...\n" +
            "###################...\n" +
            "......................\n" +
            ".#.###.#.#.#.#.#.#.#..\n" +
            ".#.#.#.#.#.#.#.#.#.#..\n" +
            ".#...#...#...#...#...#\n" +
            ".#.###.#.#.#.#.#.#.#..\n" +
            ".#.#.#.#.#.#.#.#.#.#..\n" +
            ".#...#...#...#...#...#\n" +
            "###################...\n" +
            "#.....#.....#.........\n" +
            "#.....#.....#.........\n" +
            "#.....#.....#.........\n" +
            "......................\n" +
            "......................\n" +
            "......................\n" +
            "......................\n" +
            "......................\n" +
            "......................\n" +
            "......................\n" +
            "......................\n";
        assertEquals(expectedRendering, asciiRendering);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int row = 5;
        int col = 5;
        // Flip a non-reserved data bit
        matrix[row][col] = !matrix[row][col];
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("FINDER");
        int row = 2; // Inside the top-left finder pattern
        int col = 2;
        // Flip a cell within the top-left finder pattern
        matrix[row][col] = !matrix[row][col];
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }
}