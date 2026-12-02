
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // This test ensures that Main.main() runs without exceptions or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Ensure the matrix dimensions are correct
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Ensure the matrix can be rendered to ASCII
        assertNotNull(renderedMatrix);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the matrix by flipping one non-reserved data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int dataBitIndex = dataCells.size() / 2; // Choose a middle data bit to flip
        int x = dataCells.get(dataBitIndex)[0];
        int y = dataCells.get(dataBitIndex)[1];
        matrix[x][y] = !matrix[x][y];

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload from the corrupted matrix
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the finder pattern by altering a cell
        ModuleMatrix.setCell(matrix, 0, 0, true); // Altering the center cell of the top-left finder pattern

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload from the corrupted matrix
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}