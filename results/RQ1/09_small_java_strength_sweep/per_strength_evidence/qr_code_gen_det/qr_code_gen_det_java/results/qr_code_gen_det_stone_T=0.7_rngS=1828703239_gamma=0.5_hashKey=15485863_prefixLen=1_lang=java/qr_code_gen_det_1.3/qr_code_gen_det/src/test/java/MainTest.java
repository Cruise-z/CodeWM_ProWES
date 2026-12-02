import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Smoke test to ensure Main.main() runs without exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        // Test roundtrip encoding and decoding
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String renderedAscii = Main.renderAscii(matrix);
        assertTrue(Main.validate(matrix), "Matrix validation failed");
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(originalPayload, detectedPayload, "Detected payload does not match original payload");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        // Test corruption rejection by flipping a data bit
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        flipDataBit(matrix); // Corrupt the matrix by flipping a data bit
        assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "IllegalArgumentException expected after corruption");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        // Test corruption rejection by altering a finder pattern cell
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        corruptFinderPattern(matrix, 0, 0); // Corrupt the top-left finder pattern
        assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception, "IllegalArgumentException expected after corruption");
    }

    private void flipDataBit(boolean[][] matrix) {
        // Find a data cell (not reserved) and flip it
        List<int[]> dataCells = ModuleMatrix.dataCellsOrder(matrix.length);
        for (int[] cell : dataCells) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
            break; // Flip just one data bit for testing
        }
    }

    private void corruptFinderPattern(boolean[][] matrix, int row, int col) {
        // Alter one cell in the specified finder pattern
        matrix[row][col] = !matrix[row][col];
    }
}