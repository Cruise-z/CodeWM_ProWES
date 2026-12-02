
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
        assertEquals(payload, detectedPayload, "Roundtrip encode and detect should return the original payload");
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        String expectedAscii = 
            "###############.....\n" +
            "#.............#.....\n" +
            "#.#...........#.....\n" +
            "#.#...........#.....\n" +
            "#.#...........#.....\n" +
            "#.............#.....\n" +
            "###############.....\n" +
            "...#................\n" +
            "...#................\n" +
            "...#................\n" +
            "...#................\n" +
            "...#................\n" +
            "...#................\n" +
            ".....###############\n" +
            ".....#.............#\n" +
            ".....#.##########...\n" +
            ".....#.####..####...\n" +
            ".....#.####..####...\n" +
            ".....#.##########...\n" +
            ".....#.............#\n" +
            ".....###############";

        assertEquals(expectedAscii, ascii, "ASCII rendering should match expected output");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        
        // Flip a random data bit
        for (int y = 0; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                if (!isReservedCell(x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should fail validation");
                    Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertEquals("Invalid matrix", exception.getMessage(), "Matrix with corrupted data bit should throw IllegalArgumentException on detect");
                    // Restore the bit
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in a finder pattern
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                // Top-left finder pattern
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Matrix with corrupted top-left finder pattern should fail validation");
                Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertEquals("Invalid matrix", exception.getMessage(), "Matrix with corrupted top-left finder pattern should throw IllegalArgumentException on detect");

                // Restore the bit
                matrix[y][x] = !matrix[y][x];

                // Top-right finder pattern
                matrix[y][Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + x] = 
                    !matrix[y][Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + x];
                assertFalse(Main.validate(matrix), "Matrix with corrupted top-right finder pattern should fail validation");
                exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertEquals("Invalid matrix", exception.getMessage(), "Matrix with corrupted top-right finder pattern should throw IllegalArgumentException on detect");

                // Restore the bit
                matrix[y][Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + x] = 
                    !matrix[y][Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + x];

                // Bottom-left finder pattern
                matrix[Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + y][x] = 
                    !matrix[Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + y][x];
                assertFalse(Main.validate(matrix), "Matrix with corrupted bottom-left finder pattern should fail validation");
                exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                assertEquals("Invalid matrix", exception.getMessage(), "Matrix with corrupted bottom-left finder pattern should throw IllegalArgumentException on detect");

                // Restore the bit
                matrix[Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + y][x] = 
                    !matrix[Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE + y][x];
            }
        }
    }

    private boolean isReservedCell(int x, int y) {
        Main.FinderPattern fp = new Main.FinderPattern();
        return fp.quietZoneCells(0, 0).contains(new int[]{x, y}) ||
               fp.quietZoneCells(0, Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE).contains(new int[]{x, y}) ||
               fp.quietZoneCells(Main.ModuleMatrix.MATRIX_SIZE - Main.FinderPattern.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE, 0).contains(new int[]{x, y});
    }
}