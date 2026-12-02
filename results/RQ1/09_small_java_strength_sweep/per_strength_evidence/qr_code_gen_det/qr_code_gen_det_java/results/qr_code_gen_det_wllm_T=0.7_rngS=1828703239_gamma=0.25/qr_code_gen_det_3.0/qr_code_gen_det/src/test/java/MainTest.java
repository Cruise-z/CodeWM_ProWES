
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
        assertEquals(payload, detectedPayload, "Detected payload does not match original payload after encode and detect");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII representation should not be null");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII should have exactly 21 lines for 21x21 matrix");
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data bit
        for (int y = 0; y < Main.ModuleMatrix.MATRIX_SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.MATRIX_SIZE; x++) {
                if (!isReservedCell(matrix, x, y)) {
                    matrix[y][x] = !matrix[y][x];
                    assertFalse(Main.validate(matrix), "Matrix with corrupted data bit should not be valid");
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw on invalid matrix");
                    // Restore to original for next test iteration
                    matrix[y][x] = !matrix[y][x];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in a finder pattern
        for (int fx : new int[]{0, Main.ModuleMatrix.MATRIX_SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE}) {
            for (int fy : new int[]{0, Main.ModuleMatrix.MATRIX_SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE}) {
                matrix[fy][fx] = !matrix[fy][fx];
                assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not be valid");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw on invalid matrix");
                // Restore to original for next test iteration
                matrix[fy][fx] = !matrix[fy][fx];
            }
        }
        // Check the third finder pattern in the bottom-left corner
        int blX = Main.ModuleMatrix.MATRIX_SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE;
        for (int dy = 0; dy < Main.ModuleMatrix.FINDER_SIZE; dy++) {
            for (int dx = 0; dx < Main.ModuleMatrix.FINDER_SIZE; dx++) {
                matrix[blX + dy][dx] = !matrix[blX + dy][dx];
                assertFalse(Main.validate(matrix), "Matrix with corrupted bottom-left finder pattern should not be valid");
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Detect should throw on invalid matrix");
                // Restore to original for next test iteration
                matrix[blX + dy][dx] = !matrix[blX + dy][dx];
            }
        }
    }

    private boolean isReservedCell(boolean[][] matrix, int x, int y) {
        for (int fx : new int[]{0, Main.ModuleMatrix.MATRIX_SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE}) {
            for (int fy : new int[]{0, Main.ModuleMatrix.MATRIX_SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE}) {
                if (Main.FinderPattern.validate(matrix, fx, fy)) {
                    // Check if the point is within the finder pattern or quiet zone
                    if (Math.abs(x - fx) <= Main.ModuleMatrix.QUIET_ZONE_SIZE + Main.ModuleMatrix.FINDER_SIZE - 1 &&
                        Math.abs(y - fy) <= Main.ModuleMatrix.QUIET_ZONE_SIZE + Main.ModuleMatrix.FINDER_SIZE - 1) {
                        return true;
                    }
                }
            }
        }
        // Check the third finder pattern in the bottom-left corner
        int blX = Main.ModuleMatrix.MATRIX_SIZE - Main.ModuleMatrix.FINDER_SIZE - Main.ModuleMatrix.QUIET_ZONE_SIZE;
        return Main.FinderPattern.validate(matrix, blX, 0) &&
               Math.abs(x - blX) <= Main.ModuleMatrix.QUIET_ZONE_SIZE + Main.ModuleMatrix.FINDER_SIZE - 1 &&
               Math.abs(y - 0) <= Main.ModuleMatrix.QUIET_ZONE_SIZE + Main.ModuleMatrix.FINDER_SIZE - 1;
    }
}