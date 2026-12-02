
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
        assertEquals(payload, detectedPayload, "Detected payload does not match original payload");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII string is null");
        assertFalse(ascii.isEmpty(), "Rendered ASCII string is empty");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII string does not have 21 lines");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after data corruption");
                    // Check that decoding throws an exception
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to continue checking other bits
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder patterns
        Main.FinderPattern fp = new Main.FinderPattern();
        int[][] finderPositions = {{0, 0}, {0, 14}, {14, 0}};

        for (int[] position : finderPositions) {
            int row = position[0];
            int col = position[1];
            for (int y = row; y < row + Main.FinderPattern.FINDER_SIZE; y++) {
                for (int x = col; x < col + Main.FinderPattern.FINDER_SIZE; x++) {
                    matrix[y][x] = !matrix[y][x];
                    // Check that the matrix is no longer valid
                    assertFalse(Main.validate(matrix), "Matrix should be invalid after finder corruption");
                    // Check that decoding throws an exception
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit to continue checking other bits
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        Main.ModuleMatrix mm = new Main.ModuleMatrix();
        return mm.isReserved(row, col);
    }
}