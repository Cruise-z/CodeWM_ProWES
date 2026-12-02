
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRendering() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length, "Matrix must be 21 lines tall.");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int dataSize = Main.encodeToMatrix("A").length * Main.encodeToMatrix("A")[0].length;

        // Flip one data bit
        for (int i = 0; i < dataSize; i++) {
            int r = i / 21;
            int c = i % 21;
            if (!Main.ModuleMatrix.reserveFinderZones(Main.newMatrix(21))[r][c]) {
                matrix[r][c] = !matrix[r][c];
                break;
            }
        }

        assertFalse(Main.validate(matrix), "Matrix with flipped data bit should be invalid.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw an exception.");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER_CORRUPTED";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in the top-left finder pattern
        int finderPatternSize = Main.FinderPattern.SIZE;
        int quietZoneSize = Main.FinderPattern.QUIET_ZONE_SIZE;
        int topLeftRow = quietZoneSize;
        int topLeftCol = quietZoneSize;
        int corruptRow = topLeftRow + finderPatternSize / 2;
        int corruptCol = topLeftCol + finderPatternSize / 2;

        matrix[corruptRow][corruptCol] = !matrix[corruptRow][corruptCol];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should be invalid.");
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix), "Decoding invalid matrix should throw an exception.");
    }
}