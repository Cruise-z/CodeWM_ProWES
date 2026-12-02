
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
            "#......#..#..#..#..\n" +
            "#......#..#..#..#..\n" +
            "####...####...####.\n" +
            "#......#..#..#.....\n" +
            "#......#..#..#.....\n" +
            ".............#.....\n" +
            ".............#.....\n" +
            "#......#..#..#.....\n" +
            "#......#..#..#.....\n" +
            "####...####...####.\n" +
            "...#..#..#..#......\n" +
            "...#..#..#..#......\n" +
            ".......####.......#\n" +
            "...#..#..#..#.....#\n" +
            "...#..#..#..#.....#\n" +
            ".............#.....#\n" +
            ".............#.....#\n" +
            "...#..#..#..#.....#\n" +
            "...#..#..#..#.....#\n" +
            ".......####......#.\n" +
            ".................#.";
        assertEquals(expectedAscii, ascii, "ASCII rendering does not match expected output");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a data bit
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (!isReserved(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data bit flip");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for invalid matrix");
                    // Restore the bit to continue checking other bits
                    matrix[i][j] = !matrix[i][j];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");

        // Alter a finder pattern cell
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                // Top-left finder pattern
                matrix[i][j] = !matrix[i][j];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering top-left finder pattern");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for invalid matrix");
                // Restore the bit to continue checking other bits
                matrix[i][j] = !matrix[i][j];

                // Top-right finder pattern
                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering top-right finder pattern");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for invalid matrix");
                // Restore the bit to continue checking other bits
                matrix[i][21 - 7 + j] = !matrix[i][21 - 7 + j];

                // Bottom-left finder pattern
                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j];
                assertFalse(Main.validate(matrix), "Matrix should be invalid after altering bottom-left finder pattern");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw IllegalArgumentException for invalid matrix");
                // Restore the bit to continue checking other bits
                matrix[21 - 7 + i][j] = !matrix[21 - 7 + i][j];
            }
        }
    }

    private boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) ||
               (row < 8 && col >= 14) ||
               (row >= 14 && col < 8);
    }
}