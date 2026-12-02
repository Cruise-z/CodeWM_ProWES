
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{}); // No arguments required as per design
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        // Encode a sample payload and convert the matrix to ASCII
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
        assertEquals(21, renderedMatrix.split("\n").length); // 21 lines
        for (String line : renderedMatrix.split("\n")) {
            assertEquals(21, line.length()); // 21 characters per line
        }
    }

    @Test
    public void testMatrixValidationAndDecode() {
        // Encode payload and verify matrix validity and correct data extraction
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Validate matrix
        assertTrue(Main.validate(matrix));

        // Decode payload
        String extractedPayload = Main.detectPayload(matrix);
        assertEquals(payload, extractedPayload);
    }

    @Test
    public void testMatrixDataCellCorruptionRejection() {
        // Encode payload and deliberately corrupt a data cell
        String payload = "CHECK";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Ensure matrix is valid before tampering
        assertTrue(Main.validate(matrix));

        // Deliberately alter a data cell
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        // Choose a cell not part of finder pattern or quiet zone
        for (int[] cell : dataCells) {
            if (!matrixHelper.isReserved(cell[0], cell[1])) {
                matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit
                break;
            }
        }

        // Ensure matrix is now invalid
        assertFalse(Main.validate(matrix));

        // Ensure detection fails due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testMatrixFinderPatternCorruptionRejection() {
        // Encode payload and deliberately corrupt a finder pattern
        String payload = "FINDER";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Ensure matrix is valid before tampering
        assertTrue(Main.validate(matrix));

        // Deliberately alter a cell in a finder pattern
        // Choose a cell part of the top-left finder pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (matrix[r][c]) {
                    matrix[r][c] = false; // Flip the bit
                    break;
                }
            }
        }

        // Ensure matrix is now invalid
        assertFalse(Main.validate(matrix));

        // Ensure detection fails due to corruption
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}