import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // Since Main.main does not perform any assertions or have visible side effects, we just ensure it runs without exceptions.
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testRenderAsciiStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        String expectedAscii = 
            "###########..........\n" +
            "#.....#....#.......#.\n" +
            "#.....#....#.......#.\n" +
            "#.....#....#.......#.\n" +
            "###########.......#..\n" +
            "...................#.\n" +
            "...................#.\n" +
            ".####..............#.\n" +
            "..#.#..............#.\n" +
            "...#.............###.\n" +
            "...................#.\n" +
            "...................#.\n" +
            "............#####...\n" +
            "............#.#.....\n" +
            ".............#......\n" +
            "....................\n" +
            "....................\n" +
            "....................\n" +
            "..........#####.....\n" +
            "..........#.#.......#\n" +
            "...........#........#\n";
        assertEquals(expectedAscii, asciiRendering);
    }

    @Test
    public void testValidateWithCorruptedDataBit() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit (e.g., position [8, 8])
        matrix[8][8] = !matrix[8][8];

        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testValidateWithCorruptedFinderPattern() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in the top-left finder pattern (e.g., position [3, 3])
        matrix[3][3] = !matrix[3][3];

        assertFalse(Main.validate(matrix));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}