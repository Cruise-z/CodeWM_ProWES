import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main to ensure it runs without exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testRoundTripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        Assertions.assertTrue(Main.validate(matrix));

        // Render to ASCII and check size
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertEquals(21 * 21 + 21, asciiRendering.length(), "Unexpected ASCII render dimensions.");

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, detectedPayload, "Detected payload does not match the original.");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt the matrix by flipping a single data cell
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix);
        int dataCellIndex = 0;  // Choose the first data cell for simplicity
        int[] pos = dataOrder.get(dataCellIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempt to detect payload, expecting exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt the finder pattern by flipping a single bit
        int row = FinderPattern.TOP_LEFT[0] + 3;  // Middle of the top-left pattern
        int col = FinderPattern.TOP_LEFT[1] + 3;
        matrix[row][col] = !matrix[row][col];

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempt to detect payload, expecting exception
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    // Nested class to access package-private classes from MainTest
    private static class ModuleMatrix {
        public static List<int[]> dataCellsOrder(boolean[][] m) {
            return Main.ModuleMatrix.dataCellsOrder(m);
        }
    }

    private static class FinderPattern {
        public static final int[] TOP_LEFT = {0, 0};
        public static final int[] TOP_RIGHT = {0, 14};
        public static final int[] BOTTOM_LEFT = {14, 0};
    }
}