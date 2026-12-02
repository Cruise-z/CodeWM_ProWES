
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes without exceptions
        Main.main(new String[] {});
        // No assertions needed as main asserts internally
    }

    @Test
    public void testEncodeToMatrixAndRenderAscii() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Verify dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify ASCII rendering is correct
        assertNotNull(renderedMatrix);
        assertTrue(renderedMatrix.contains("\n"));
        assertEquals(21, renderedMatrix.split("\n").length);

        // Verify the matrix can be validated
        assertTrue(Main.validate(matrix));

        // Verify the payload can be detected
        assertEquals(payload, Main.detectPayload(matrix));
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(21);
        for (int[] cell : dataCells) {
            if (!matrix[cell[1]][cell[0]]) { // Ensure we flip a 0 to 1
                matrix[cell[1]][cell[0]] = true;
                break;
            }
        }

        // Verify validation fails
        assertFalse(Main.validate(matrix));

        // Verify decoding throws exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the top-left finder pattern
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = !matrix[y][x];
            }
        }

        // Verify validation fails
        assertFalse(Main.validate(matrix));

        // Verify decoding throws exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}