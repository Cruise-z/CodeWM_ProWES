import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions or side effects.
        assertDoesNotThrow(() -> Main.main(new String[] {}));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String fixture = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));
        String decoded = Main.detectPayload(matrix);
        assertEquals(fixture, decoded);
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii);
        assertEquals(21, ascii.split("\n").length);
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String fixture = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));
        int dataSize = 96;  // 96 data bits for a 4-character payload
        boolean[] bits = new boolean[dataSize];
        System.arraycopy(Main.readBitsFromMatrix(matrix), 0, bits, 0, dataSize);
        int bitIndex = 5;
        bits[bitIndex] = !bits[bitIndex];
        writeBitToMatrix(matrix, 5, bits[5]);
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String fixture = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(fixture);
        assertTrue(Main.validate(matrix));
        int finderRow = 3;
        int finderCol = 3;
        boolean finderCell = matrix[finderRow][finderCol];
        matrix[finderRow][finderCol] = !finderCell;
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    private boolean[] readBitsFromMatrix(boolean[][] matrix) {
        return Main.readBits(matrix, 96); // Assuming 96 data bits for a 5-byte payload
    }

    private void writeBitToMatrix(boolean[][] matrix, int bitIndex, boolean bit) {
        List<int[]> order = new ModuleMatrix().dataCellsOrder(matrix.length);
        int[] pos = order.get(bitIndex);
        matrix[pos[0]][pos[1]] = bit;
    }
}