
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and assert it completes without exceptions
        Main.main(new String[] {});
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Check dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Check ASCII rendering
        assertNotNull(renderedMatrix);
        assertEquals(21, renderedMatrix.split("\n").length);
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Validate matrix
        assertTrue(Main.validate(matrix));

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // corrupt a data bit
        for (int r = 0; r < 21; r++) {
            for (int c = 0; c < 21; c++) {
                if (!isReservedOrQuieter(r, c)) {
                    matrix[r][c] = !matrix[r][c];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // corrupt a finder pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (r >= 0 && r <= 6 && c >= 0 && c <= 6) {
                    matrix[r][c] = !matrix[r][c];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit
                    matrix[r][c] = !matrix[r][c];
                }

                if (r >= 0 && r <= 6 && c >= 14 && c <= 20) {
                    matrix[r][c] = !matrix[r][c];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit
                    matrix[r][c] = !matrix[r][c];
                }

                if (r >= 14 && r <= 20 && c >= 0 && c <= 6) {
                    matrix[r][c] = !matrix[r][c];
                    assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
                    // Restore the bit
                    matrix[r][c] = !matrix[r][c];
                }
            }
        }
    }

    private boolean isReservedOrQuieter(int row, int col) {
        // Check for finder pattern and quiet zones
        return reservedCells(row, col) || reservedCells(row + 1, col) || reservedCells(row - 1, col)
                || reservedCells(row, col + 1) || reservedCells(row, col - 1)
                || reservedCells(row + 1, col + 1) || reservedCells(row - 1, col - 1)
                || reservedCells(row - 1, col + 1) || reservedCells(row + 1, col - 1);
    }

    private boolean reservedCells(int row, int col) {
        // Check for finder pattern placement
        return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
               (row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
               (row >= 14 && row <= 20 && col >= 0 && col <= 6);
    }
}