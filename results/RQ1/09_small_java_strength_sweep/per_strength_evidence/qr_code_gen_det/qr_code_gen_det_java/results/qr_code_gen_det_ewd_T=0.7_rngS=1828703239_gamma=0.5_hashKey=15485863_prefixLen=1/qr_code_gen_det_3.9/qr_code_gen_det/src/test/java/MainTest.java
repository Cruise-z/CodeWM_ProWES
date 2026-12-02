import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the generated matrix.
        Assertions.assertTrue(Main.validate(matrix));

        // Render to ensure it's consistent.
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertNotNull(asciiRendering);

        // Detect the payload from the matrix.
        String detectedPayload = Main.detectPayload(matrix);

        // Assert that the detected payload matches the original payload.
        Assertions.assertEquals(originalPayload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in one data cell.
        flipDataBit(matrix);

        // Validate the matrix which should fail now due to corruption.
        Assertions.assertFalse(Main.validate(matrix));

        // Attempting to detect payload should throw IllegalArgumentException.
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in the top-left finder pattern.
        flipFinderPatternCell(matrix, 0, 0, 0, 0);

        // Validate the matrix which should fail now due to corruption.
        Assertions.assertFalse(Main.validate(matrix));

        // Attempting to detect payload should throw IllegalArgumentException.
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    /**
     * Flips a single data cell in the matrix.
     * @param matrix The boolean matrix.
     */
    private void flipDataBit(boolean[][] matrix) {
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int index = (dataOrder.size() - 1) / 2;  // Choose middle data cell
        int[] pos = dataOrder.get(index);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
    }

    /**
     * Flips a single cell in the finder pattern.
     * @param matrix The boolean matrix.
     * @param finderX Top-left x-coordinate of the finder pattern.
     * @param finderY Top-left y-coordinate of the finder pattern.
     * @param offsetX Offset in the finder pattern to modify.
     * @param offsetY Offset in the finder pattern to modify.
     */
    private void flipFinderPatternCell(boolean[][] matrix, int finderX, int finderY, int offsetX, int offsetY) {
        int cellX = finderX + offsetX;
        int cellY = finderY + offsetY;
        matrix[cellX][cellY] = !matrix[cellX][cellY];
    }
}