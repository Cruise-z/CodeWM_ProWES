import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main to ensure it runs without exceptions or side effects.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        Assertions.assertTrue(Main.validate(matrix));

        // Render to ASCII for stability
        String rendered = Main.renderAscii(matrix);
        Assertions.assertNotNull(rendered);
        Assertions.assertEquals(21, rendered.split("\n").length);

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one data bit
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(ModuleMatrix.newMatrix(21).length);
        if (!dataOrder.isEmpty()) {
            int[] corruptCell = dataOrder.get(0);
            matrix[corruptCell[0]][corruptCell[1]] = !matrix[corruptCell[0]][corruptCell[1]];
        }

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempting to detect payload should throw IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one cell of the top-left finder pattern
        int row = 0;
        int col = 0;
        matrix[row][col] = !matrix[row][col];

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempting to detect payload should throw IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}