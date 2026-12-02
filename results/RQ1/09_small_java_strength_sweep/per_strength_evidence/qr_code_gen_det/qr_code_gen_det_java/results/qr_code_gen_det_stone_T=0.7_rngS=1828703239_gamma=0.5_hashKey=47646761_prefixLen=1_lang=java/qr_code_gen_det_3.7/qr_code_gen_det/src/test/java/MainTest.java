import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main completes without exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "CORRUPT";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int bitIndexToFlip = 53; // Flip some data bit, skipping reserved bits
        boolean[][] corruptMatrix = flipBit(matrix, bitIndexToFlip);
        assertFalse(Main.validate(corruptMatrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(corruptMatrix));
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        int finderRow = 0;
        int finderCol = 0;
        matrix[finderRow][finderCol] = !matrix[finderRow][finderCol]; // Corrupt a finder pattern bit
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testAsciiRenderingStability() {
        String payload = "RENDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String ascii = Main.renderAscii(matrix);
        assertEquals(21, ascii.split("\n").length); // Ensure 21 lines
        for (String line : ascii.split("\n")) {
            assertEquals(21, line.length()); // Ensure each line has 21 characters
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Unexpected character in ASCII representation: " + c);
            }
        }
    }

    private boolean[][] flipBit(boolean[][] matrix, int bitIndex) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> order = moduleMatrix.dataCellsOrder(matrix.length);
        int[] pos = order.get(bitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
        return matrix;
    }
}