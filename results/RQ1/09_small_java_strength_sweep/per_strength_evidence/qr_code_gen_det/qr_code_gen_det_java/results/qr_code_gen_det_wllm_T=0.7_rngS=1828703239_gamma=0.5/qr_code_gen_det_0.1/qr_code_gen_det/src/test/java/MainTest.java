import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Render ASCII and check format
        String ascii = Main.renderAscii(matrix);
        String[] lines = ascii.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                if (!ModuleMatrix.isReserved(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix));
                    // Restore the bit for next iteration
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
        for (int[] corner : corners) {
            int row = corner[0];
            int col = corner[1];
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    matrix[row + r][col + c] = !matrix[row + r][col + c];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    assertFalse(Main.validate(matrix));
                    // Restore the bit for next iteration
                    matrix[row + r][col + c] = !matrix[row + r][col + c];
                }
            }
        }
    }

    // Helper class to access package-private method
    private static class ModuleMatrix {
        private static boolean isReserved(int row, int col) {
            int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
            for (int[] corner : corners) {
                int r = corner[0];
                int c = corner[1];
                if (Math.abs(row - r) <= 7 && Math.abs(col - c) <= 7) {
                    return true;
                }
            }
            return false;
        }
    }
}