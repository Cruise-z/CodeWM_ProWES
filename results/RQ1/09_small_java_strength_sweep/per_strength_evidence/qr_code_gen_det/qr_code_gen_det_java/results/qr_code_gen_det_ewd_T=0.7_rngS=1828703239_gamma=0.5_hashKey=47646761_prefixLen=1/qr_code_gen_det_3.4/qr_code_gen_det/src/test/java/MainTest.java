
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
        int dataSize = Main.MODULE_MATRIX.SIZE * Main.MODULE_MATRIX.SIZE - Main.MODULE_MATRIX.dataCellsOrder(Main.MODULE_MATRIX.SIZE).size();

        // Flip one data bit
        List<int[]> dataCells = Main.MODULE_MATRIX.dataCellsOrder(Main.MODULE_MATRIX.SIZE);
        int bitIndex = dataSize / 2;  // Flip middle bit
        int[] pos = dataCells.get(bitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a cell in the top-left finder pattern
        int topLeftFinderX = 0;
        int topLeftFinderY = 0;
        int corruptionX = topLeftFinderX + Main.FinderPattern.SIZE / 2;
        int corruptionY = topLeftFinderY + Main.FinderPattern.SIZE / 2;

        matrix[corruptionY][corruptionX] = !matrix[corruptionY][corruptionX];

        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}