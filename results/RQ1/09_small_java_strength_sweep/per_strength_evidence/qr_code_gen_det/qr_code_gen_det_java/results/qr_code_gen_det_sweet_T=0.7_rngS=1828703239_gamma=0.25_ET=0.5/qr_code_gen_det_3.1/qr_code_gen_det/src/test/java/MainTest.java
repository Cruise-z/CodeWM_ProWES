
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
        assertFalse(ascii.isEmpty(), "Rendered ASCII representation should not be empty");
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII representation should have 21 lines");

        boolean isValid = Main.validate(matrix);
        assertTrue(isValid, "Matrix should be valid after encoding");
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
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted data bit should not be decodable");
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
        // Corrupt one of the finder patterns
        Main.FinderPattern fp = new Main.FinderPattern();
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                // Top-left finder pattern
                matrix[y][x] = !matrix[y][x];
                assertFalse(Main.validate(matrix), "Matrix with corrupted top-left finder pattern should be invalid");
                // Restore the bit
                matrix[y][x] = !matrix[y][x];

                // Top-right finder pattern
                matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y] = !matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y];
                assertFalse(Main.validate(matrix), "Matrix with corrupted top-right finder pattern should be invalid");
                // Restore the bit
                matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y] = !matrix[y][Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y];

                // Bottom-left finder pattern
                matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y][x] = !matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y][x];
                assertFalse(Main.validate(matrix), "Matrix with corrupted bottom-left finder pattern should be invalid");
                // Restore the bit
                matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y][x] = !matrix[Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - y][x];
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