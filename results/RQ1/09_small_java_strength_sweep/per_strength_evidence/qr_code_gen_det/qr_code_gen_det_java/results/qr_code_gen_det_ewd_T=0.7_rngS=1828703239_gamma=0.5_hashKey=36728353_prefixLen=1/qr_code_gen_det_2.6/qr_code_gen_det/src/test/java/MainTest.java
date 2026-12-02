import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    void testMainSmokeRun() {
        // Run the main method to ensure it executes without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRepresentation = Main.renderAscii(matrix);
        String expectedAscii = 
            "###############............\n" +
            "#.....#####.....#####.....#\n" +
            "#.....#####.....#####.....#\n" +
            "#.....#####.....#####.....#\n" +
            "###############............\n" +
            "...........................\n" +
            "...#.#.#...................\n" +
            "...#####...................\n" +
            "...#.#.#...................\n" +
            "...........................\n" +
            "............###############\n" +
            "............#.....#####.....#\n" +
            "............#.....#####.....#\n" +
            "............#.....#####.....#\n" +
            "............###############..\n" +
            "...........................\n" +
            "...#.#.#...................\n" +
            "...#####...................\n" +
            "...#.#.#...................\n" +
            "...........................\n" +
            "............#...#.#####.....#\n" +
            "............#...#.#.#.#.....#\n" +
            "............#...#####.....#\n" +
            "............#...#.#.#.#.....#\n" +
            "............#...#.#####.....#\n";

        assertEquals(expectedAscii, asciiRepresentation);
    }

    @Test
    void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip one data bit (non-reserved)
        matrix[1][1] = !matrix[1][1];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Alter one cell in the top-left finder
        matrix[2][2] = !matrix[2][2];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}