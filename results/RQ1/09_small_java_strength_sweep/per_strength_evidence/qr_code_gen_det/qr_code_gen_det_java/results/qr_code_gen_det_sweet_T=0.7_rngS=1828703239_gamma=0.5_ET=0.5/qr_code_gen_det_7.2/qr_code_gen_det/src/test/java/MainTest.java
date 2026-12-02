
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

        // Flip a random valid data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        for (int[] cell : dataCells) {
            if (!isFinderOrQuietZoneCell(cell[0], cell[1])) {
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
                break;
            }
        }

        // Validate matrix should fail
        assertFalse(Main.validate(matrix));

        // Detect payload should throw IllegalArgumentException
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix.", exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (r == 0 || r == 6 || c == 0 || c == 6 || (r == 2 && c >= 2 && c <= 4)
                    || (r == 4 && c >= 2 && c <= 4) || (r >= 2 && r <= 4 && c == 2)
                    || (r >= 2 && r <= 4 && c == 4)) {
                    matrix[r][c] = !matrix[r][c];
                    break;
                }
            }
        }

        // Validate matrix should fail
        assertFalse(Main.validate(matrix));

        // Detect payload should throw IllegalArgumentException
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix.", exception.getMessage());
    }

    private boolean isFinderOrQuietZoneCell(int row, int col) {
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