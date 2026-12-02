
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects
        Main.main(new String[]{}); // No arguments expected for Main.main()
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Check ASCII rendering size (21 lines)
        String[] lines = renderedMatrix.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testValidateAndDetectPayload() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Validate matrix
        assertTrue(Main.validate(matrix));

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(fixturePayload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // Corrupt one data cell
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                if (!ModuleMatrix.isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    // Validate matrix should now fail
                    assertFalse(Main.validate(matrix));

                    // Detect payload should throw IllegalArgumentException
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

                    // Restore cell for next iteration
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String fixturePayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(fixturePayload);

        // List of finder pattern top-left corners
        int[][] finderPositions = {{0, 0}, {0, 14}, {14, 0}};

        for (int[] position : finderPositions) {
            int row = position[0];
            int col = position[1];

            // Reserve a copy of the finder pattern
            boolean[][] copyMatrix = new boolean[21][21];
            for (int r = 0; r < 21; r++) {
                System.arraycopy(matrix[r], 0, copyMatrix[r], 0, 21);
            }

            // Corrupt one cell in the finder pattern
            for (int r = row - 3; r <= row + 3; r++) {
                for (int c = col - 3; c <= col + 3; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        matrix[r][c] = !matrix[r][c];
                        // Validate matrix should now fail
                        assertFalse(Main.validate(matrix));

                        // Detect payload should throw IllegalArgumentException
                        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));

                        // Restore cell for next iteration
                        System.arraycopy(copyMatrix[r], 0, matrix[r], 0, 21);
                    }
                }
            }
        }
    }
}