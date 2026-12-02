
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "###################.........\n" +
            "#......#.....#.....#.......#\n" +
            "#......#.....#.....#.......#\n" +
            "#......#.....#.....#.......#\n" +
            "#############.....#.......#\n" +
            "#......#.....#.....#.......#\n" +
            "#......#.....#.....#.......#\n" +
            "#......#.....#.....#.......#\n" +
            "...........................\n" +
            "...#.......................#\n" +
            "...#.......................#\n" +
            "...#.......................#\n" +
            ".............#.....#.....#\n" +
            ".............#.....#.....#\n" +
            ".............#.....#.....#\n" +
            ".............#.###.#.....#\n" +
            ".............#.###.#.....#\n" +
            ".............#.###.#.....#\n" +
            ".............#.....#.....#\n" +
            ".............#.....#.....#\n" +
            ".............#.....#.....#\n";
        assertEquals(expectedAscii, ascii, "ASCII rendering does not match expected output");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Flip a random data bit
        for (int y = 0; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }
        assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                     "DetectPayload should throw IllegalArgumentException for corrupted matrix");
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        // Alter a finder pattern cell
        for (int y : new int[]{0, 6, 14}) {
            for (int x : new int[]{0, 6, 14}) {
                // Avoid the center cell of the finder pattern
                if (!(y == 3 && x == 3)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }
        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix),
                     "DetectPayload should throw IllegalArgumentException for corrupted matrix");
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of the reserved area (finder patterns and quiet zones)
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check the 9x9 reserved area around the center
                if (Math.abs(y - y) < 9 && Math.abs(x - x) < 9) {
                    return true;
                }
            }
        }
        // Check the third finder pattern at bottom-left corner
        if ((row >= 14 && row < 21) && (col >= 0 && col < 7)) {
            return true;
        }
        return false;
    }
}