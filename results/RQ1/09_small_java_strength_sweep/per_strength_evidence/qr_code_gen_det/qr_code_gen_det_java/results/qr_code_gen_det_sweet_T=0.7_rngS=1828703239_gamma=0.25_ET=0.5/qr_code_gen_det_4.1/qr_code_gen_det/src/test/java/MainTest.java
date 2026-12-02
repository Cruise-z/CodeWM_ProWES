
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainMethod_smokeRun() {
        // Call the main method and ensure it returns without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeToMatrixAndDetectPayload_roundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match the original payload after encode and decode.");

        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "Rendered ASCII must not be null.");
        assertFalse(ascii.isEmpty(), "Rendered ASCII must not be empty.");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII must have exactly 21 lines for a 21x21 matrix.");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix must be valid after encoding.");
    }

    @Test
    public void testDataCorruption_detectionAndRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random valid data bit in the matrix
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        // Matrix should no longer be valid after corruption
        assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption.");

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message must not be null upon failure of detecting from corrupted matrix.");
    }

    @Test
    public void testFinderPatternCorruption_detectionAndRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a cell in a finder pattern to corrupt it
        // Choose the center cell of the top-left finder pattern for simplicity
        Main.FinderPattern fp = new Main.FinderPattern();
        int y = 3, x = 3;
        matrix[y][x] = !matrix[y][x];

        // Matrix should no longer be valid after corruption
        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption.");

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception message must not be null upon failure of detecting from corrupted matrix.");
    }

    private boolean isReservedCell(int row, int col) {
        Main.FinderPattern fp = new Main.FinderPattern();
        // Check top-left finder pattern and quiet zone
        for (int dy = -fp.QUIET_ZONE_SIZE; dy <= fp.FINDER_SIZE + fp.QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -fp.QUIET_ZONE_SIZE; dx <= fp.FINDER_SIZE + fp.QUIET_ZONE_SIZE - 1; dx++) {
                if (Math.abs(dy) <= fp.FINDER_SIZE - 1 + fp.QUIET_ZONE_SIZE && Math.abs(dx) <= fp.FINDER_SIZE - 1 + fp.QUIET_ZONE_SIZE) {
                    int y = 0 + dy;
                    int x = 0 + dx;
                    if (y == row && x == col) {
                        return true;
                    }
                }
            }
        }
        // Check top-right finder pattern and quiet zone
        for (int dy = -fp.QUIET_ZONE_SIZE; dy <= fp.FINDER_SIZE + fp.QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -fp.QUIET_ZONE_SIZE; dx <= fp.FINDER_SIZE + fp.QUIET_ZONE_SIZE - 1; dx++) {
                if (Math.abs(dy) <= fp.FINDER_SIZE - 1 + fp.QUIET_ZONE_SIZE && Math.abs(dx) <= fp.FINDER_SIZE - 1 + fp.QUIET_ZONE_SIZE) {
                    int y = 0 + dy;
                    int x = 14 + dx;
                    if (y == row && x == col) {
                        return true;
                    }
                }
            }
        }
        // Check bottom-left finder pattern and quiet zone
        for (int dy = -fp.QUIET_ZONE_SIZE; dy <= fp.FINDER_SIZE + fp.QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -fp.QUIET_ZONE_SIZE; dx <= fp.FINDER_SIZE + fp.QUIET_ZONE_SIZE - 1; dx++) {
                if (Math.abs(dy) <= fp.FINDER_SIZE - 1 + fp.QUIET_ZONE_SIZE && Math.abs(dx) <= fp.FINDER_SIZE - 1 + fp.QUIET_ZONE_SIZE) {
                    int y = 14 + dy;
                    int x = 0 + dx;
                    if (y == row && x == col) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}