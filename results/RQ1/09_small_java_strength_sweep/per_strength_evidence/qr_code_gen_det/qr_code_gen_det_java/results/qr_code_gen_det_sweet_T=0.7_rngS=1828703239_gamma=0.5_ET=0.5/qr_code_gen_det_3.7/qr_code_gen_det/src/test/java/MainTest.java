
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

        // Verify the matrix dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify the rendering is stable and correct size
        assertEquals(21, renderedMatrix.split("\n").length);
        for (String line : renderedMatrix.split("\n")) {
            assertEquals(21, line.length());
        }
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a random non-reserved data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        assertFalse(dataCells.isEmpty());

        int[] cellToFlip = dataCells.get(0);
        matrix[cellToFlip[1]][cellToFlip[0]] = !matrix[cellToFlip[1]][cellToFlip[0]];

        assertFalse(Main.validate(matrix));

        // Detection should throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        // Top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));

        // Detection should throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}