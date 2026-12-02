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
        String asciiRendering = Main.renderAscii(matrix);

        Assertions.assertTrue(asciiRendering.length() == 21 * 22, "Rendered ASCII should be 21 rows with \\n");
        Assertions.assertTrue(Main.validate(matrix), "Validated matrix should be true");

        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, detectedPayload, "Detected payload should match original payload");
    }

    @Test
    public void testDataBitFlipping() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally flipping a random valid data cell bit
        List<int[]> dataOrder = Main.ModuleMatrix.dataCellsOrder(matrix);
        if (!dataOrder.isEmpty()) {
            int[] cell = dataOrder.get(0);
            int row = cell[0];
            int col = cell[1];
            matrix[row][col] = !matrix[row][col];

            Assertions.assertFalse(Main.validate(matrix), "Flipped matrix should be invalid");

            try {
                Main.detectPayload(matrix);
                Assertions.fail("Expected IllegalArgumentException for corrupt matrix");
            } catch (IllegalArgumentException e) {
                // Expected behavior
            }
        }
    }

    @Test
    public void testFinderPatternAlteration() {
        boolean[][] matrix = Main.encodeToMatrix("HELLO");

        // Altering a cell in the top-left finder pattern
        int row = 0;
        int col = 0;
        matrix[row][col] = !matrix[row][col];

        Assertions.assertFalse(Main.validate(matrix), "Modified matrix with corrupted FinderPattern should be invalid");

        try {
            Main.detectPayload(matrix);
            Assertions.fail("Expected IllegalArgumentException for corrupt matrix");
        } catch (IllegalArgumentException e) {
            // Expected behavior
        }
    }
}