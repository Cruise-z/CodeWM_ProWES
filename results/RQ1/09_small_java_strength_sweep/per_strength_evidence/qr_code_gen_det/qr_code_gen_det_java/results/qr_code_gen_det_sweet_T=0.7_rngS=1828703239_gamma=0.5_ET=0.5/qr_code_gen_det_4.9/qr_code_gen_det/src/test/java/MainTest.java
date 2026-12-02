
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes without exceptions
        Main.main(new String[] {});
        // No assertions needed as the main method itself has assertions for validation
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertFalse(renderedMatrix.isEmpty());
        assertTrue(renderedMatrix.chars().anyMatch(c -> c == '#' || c == '.'));
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        assertTrue(Main.validate(matrix));
        assertEquals(payload, Main.detectPayload(matrix));

        // Check overflow handling
        String longPayload = "A".repeat(250);
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.encodeToMatrix(longPayload));
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        for (int[] cell : dataCells) {
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];
            break; // Only need to flip one bit for testing
        }

        assertFalse(Main.validate(matrix));
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        // Top-left corner of the finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        assertNotNull(exception.getMessage());
    }
}