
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
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21 * 22, ascii.length(), "Matrix must render to 21 lines with newline");

        assertTrue(Main.validate(matrix), "Matrix must be valid after encoding");
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload must match original");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int[] cellToCorrupt = dataCells.get(0); // Choose the first data cell
        matrix[cellToCorrupt[0]][cellToCorrupt[1]] = !matrix[cellToCorrupt[0]][cellToCorrupt[1]];

        assertFalse(Main.validate(matrix), "Matrix must be invalid after data corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception must have a message");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one of the finder pattern cells
        FinderPattern fp = new FinderPattern();
        int row = 0; // Top-left finder pattern
        int col = 0;
        for (int y = 0; y < FinderPattern.FINDER_SIZE; y++) {
            for (int x = 0; x < FinderPattern.FINDER_SIZE; x++) {
                if (fp.FINDER_PATTERN_TEMPLATE[y][x] == 1) {
                    matrix[row + y][col + x] = !matrix[row + y][col + x];
                    break;
                }
            }
        }

        assertFalse(Main.validate(matrix), "Matrix must be invalid after finder pattern corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage(), "Exception must have a message");
    }
}