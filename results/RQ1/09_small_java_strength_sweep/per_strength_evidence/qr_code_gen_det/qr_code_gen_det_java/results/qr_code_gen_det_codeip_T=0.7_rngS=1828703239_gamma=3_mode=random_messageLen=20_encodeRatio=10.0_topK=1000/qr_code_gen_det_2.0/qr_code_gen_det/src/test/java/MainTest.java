import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main completes without throwing any exceptions.
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() throws Exception {
        // Test roundtrip encoding and decoding of a payload.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);

        // Validate the matrix to ensure it's correct.
        assertTrue(Main.validate(matrix));
    }

    @Test
    public void testAsciiRenderingStability() throws Exception {
        // Test that ASCII rendering is stable and matches the expected output.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String asciiRendering = Main.renderAscii(matrix);
        assertEquals("#..............#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#..............#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#.....#####....#\n" +
                     "#..............#\n" +
                     "######.....#####\n" +
                     "######.....#####\n" +
                     "######.....#####\n" +
                     "#..............#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#.......#......#\n" +
                     "#..............#\n", asciiRendering);
    }

    @Test
    public void testDataCorruptionRejection() throws Exception {
        // Flip one data bit in the matrix and verify that validation fails and detection throws an exception.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a non-reserved data bit
        for (int i = 8; i < 21; i++) { // Avoid reserved cells
            for (int j = 8; j < 21; j++) {
                if (!isReservedCell(i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    break;
                }
            }
        }

        // Validation should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    @Test
    public void testFinderCorruptionRejection() throws Exception {
        // Modify a cell in a finder pattern and verify that validation fails and detection throws an exception.
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Modify a cell in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        // Validation should fail
        assertFalse(Main.validate(matrix));

        // Detection should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of a reserved area (finder pattern or quiet zone)
        return (row < 8 && col < 8) || // Top-left finder pattern and quiet zone
               (row < 8 && col > 13) || // Top-right finder pattern and quiet zone
               (row > 13 && col < 8); // Bottom-left finder pattern and quiet zone
    }
}