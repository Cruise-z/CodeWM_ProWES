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

        // Render to ASCII for stability
        String asciiRepresentation = Main.renderAscii(matrix);

        // Expected ASCII representation for debugging
        String expectedAscii = ".######....##.............\n" +
                               "#.......#.##.............\n" +
                               "#.......##.............##\n" +
                               "#...................#####\n" +
                               "#...................#\n" +
                               "#####................#\n" +
                               "##.................#######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######\n" +
                               "##.................######";

        Assertions.assertEquals(expectedAscii, asciiRepresentation);

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);

        Assertions.assertEquals(originalPayload, detectedPayload);
    }

    @Test
    public void testDataBitCorruption() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one data cell
        int row = 0, col = 0;
        while (matrix[row][col]) {  // Skip over finder and reserved cells
            col++;
            if (col >= Main.ModuleMatrix.SIZE) {
                row++;
                col = 0;
            }
        }
        matrix[row][col] = !matrix[row][col];

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempting to detect payload should throw IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderCorruption() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupt one cell of the top-left finder pattern
        int row = 0, col = 0;
        matrix[row][col] = !matrix[row][col];

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempting to detect payload should throw IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}