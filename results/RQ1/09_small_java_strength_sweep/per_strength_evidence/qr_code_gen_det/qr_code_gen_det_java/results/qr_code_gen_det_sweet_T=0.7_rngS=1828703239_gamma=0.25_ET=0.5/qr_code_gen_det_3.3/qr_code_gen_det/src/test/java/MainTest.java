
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
        assertEquals(21, ascii.split("\n").length, "Rendered ASCII representation should have 21 lines for 21x21 matrix");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data cell
        for (int y = 0; y < Main.ModuleMatrix.SIZE; y++) {
            for (int x = 0; x < Main.ModuleMatrix.SIZE; x++) {
                if (!isReservedCell(y, x)) {
                    matrix[y][x] = !matrix[y][x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted data cell should not be valid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted data cell should throw IllegalArgumentException on detect");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in the top-left finder pattern
        for (int y = 0; y < Main.FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < Main.FinderPattern.FINDER_SIZE; x++) {
                matrix[y][x] = !matrix[y][x];
                break;
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should not be valid");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Matrix with corrupted finder pattern should throw IllegalArgumentException on detect");
    }

    private boolean isReservedCell(int row, int col) {
        Main.FinderPattern fp = new Main.FinderPattern();
        return fp.quietZoneCells(0, 0).contains(new int[]{row, col}) ||
               fp.quietZoneCells(0, Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - Main.FinderPattern.QUIET_ZONE_SIZE).contains(new int[]{row, col}) ||
               fp.quietZoneCells(Main.ModuleMatrix.SIZE - Main.FinderPattern.FINDER_SIZE - Main.FinderPattern.QUIET_ZONE_SIZE, 0).contains(new int[]{row, col});
    }
}