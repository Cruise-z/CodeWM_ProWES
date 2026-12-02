
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes successfully without exceptions
        Main.main(new String[]{});  // No arguments expected for deterministic flow
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertNotNull(matrix, "Matrix should not be null");

        // Check dimensions
        assertEquals(21, matrix.length, "Matrix should be 21x21");
        for (boolean[] row : matrix) {
            assertEquals(21, row.length, "Each row should have 21 cells");
        }

        // Validate matrix
        assertTrue(Main.validate(matrix), "Matrix validation should pass");

        // Check ASCII rendering
        String ascii = Main.renderAscii(matrix);
        assertNotNull(ascii, "ASCII rendering should not be null");
        assertEquals(21, ascii.split("\n").length, "ASCII rendering should have 21 lines");
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a single data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        assertFalse(order.isEmpty(), "Data cell order should contain cells");

        // Ensure we pick a non-reserved cell
        for (int[] pos : order) {
            if (!matrix[pos[0]][pos[1]]) {  // Ensure we flip a true bit to false for testing
                matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];  // Flip the bit
                break;
            }
        }

        // Validate and detect payload after corruption
        assertFalse(Main.validate(matrix), "Matrix validation should fail after corruption");

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Exception message should be provided");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a single cell in a finder pattern
        ModuleMatrix matrixHelper = new ModuleMatrix();
        for (int y : new int[]{0, 7, 14}) {
            for (int x : new int[]{0, 7, 14}) {
                if (matrix[y][x]) {
                    matrix[y][x] = !matrix[y][x];  // Flip the bit
                }
            }
        }

        // Validate and detect payload after corruption
        assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage(), "Exception message should be provided");
    }
}