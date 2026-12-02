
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
                    // Restore the bit to its original state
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
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                // Top-left finder pattern
                matrix[y][x] = !matrix[y][x];
                // Check that the matrix is no longer valid
                assertFalse(Main.validate(matrix), "Matrix should be invalid after top-left finder pattern corruption");
                // Check that decoding throws an exception
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state
                matrix[y][x] = !matrix[y][x];

                // Top-right finder pattern
                matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - x - 1] = !matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - x - 1];
                // Check that the matrix is no longer valid
                assertFalse(Main.validate(matrix), "Matrix should be invalid after top-right finder pattern corruption");
                // Check that decoding throws an exception
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state
                matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - x - 1] = !matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - x - 1];

                // Bottom-left finder pattern
                matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y - 1][x] = !matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y - 1][x];
                // Check that the matrix is no longer valid
                assertFalse(Main.validate(matrix), "Matrix should be invalid after bottom-left finder pattern corruption");
                // Check that decoding throws an exception
                assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                // Restore the bit to its original state
                matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y - 1][x] = !matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y - 1][x];
            }
        }
    }

    private boolean isReservedCell(int row, int col) {
        // Check top-left finder pattern and quiet zone
        if ((row < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE && col < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE)
            || (row < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE && col >= Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - Main.FinderPattern.QUIET_ZONE_SIZE)
            || (row >= Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - Main.FinderPattern.QUIET_ZONE_SIZE && col < Main.FinderPattern.FINDER_SIZE + Main.FinderPattern.QUIET_ZONE_SIZE)) {
            return true;
        }
        return false;
    }
}