import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Ensure that the main method runs without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testAsciiRenderingStability() {
        String expectedAscii = 
            "#######.....#####.....#####\n" +
            "#.....#.##.#.....##.#.....#\n" +
            "#.....#.##.#.....##.#.....#\n" +
            "#######.....#####.....#####\n" +
            "#.....##.....##.....##.....\n" +
            "#.....##.....##.....##.....\n" +
            "#######.....#####.....#####\n" +
            "...........................\n" +
            "...###............###.....\n" +
            "...#.#............#.#.....\n" +
            "...###............###.....\n" +
            "...........................\n" +
            "...###............###.....\n" +
            "...#.#............#.#.....\n" +
            "...###............###.....\n" +
            "...........................\n" +
            "...###............###.....\n" +
            "...#.#............#.#.....\n" +
            "...###............###.....\n" +
            "...........................\n" +
            "#####.....#####.....#####..\n" +
            "#.....#.##.#.....##.#.....#\n" +
            "#.....#.##.#.....##.#.....#\n" +
            "#######.....#####.....#####";
        
        boolean[][] matrix = Main.encodeToMatrix("HELLO");
        String asciiRepresentation = Main.renderAscii(matrix);
        
        assertEquals(expectedAscii, asciiRepresentation);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (ensure not in reserved area)
        matrix[1][1] = !matrix[1][1];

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
        
        // Modify one cell of the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}