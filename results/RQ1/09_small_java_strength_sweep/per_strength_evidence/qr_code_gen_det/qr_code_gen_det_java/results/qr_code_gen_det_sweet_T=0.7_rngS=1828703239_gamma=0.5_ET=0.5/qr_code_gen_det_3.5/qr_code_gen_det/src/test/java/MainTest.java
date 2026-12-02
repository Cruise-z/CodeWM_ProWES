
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

        // Verify the rendered output has the correct dimensions and characters
        String[] lines = renderedMatrix.split("\n");
        assertEquals(21, lines.length);
        for (String line : lines) {
            assertEquals(21, line.length());
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.');
            }
        }
    }

    @Test
    public void testValidateAndDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Detect the payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt the matrix by flipping a single data bit
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        int dataCellIndex = dataCells.size() / 2; // Choose a middle data cell
        int[] cell = dataCells.get(dataCellIndex);
        matrix[cell[1]][cell[0]] = !matrix[cell[1]][cell[0]]; // Flip the bit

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

        // Corrupt the finder pattern by altering a single cell
        FinderPattern fp = new FinderPattern();
        List<int[]> quietZoneCells = fp.quietZoneCells(0, 0);
        int corruptionCellIndex = quietZoneCells.size() / 2; // Choose a middle quiet zone cell
        int[] cell = quietZoneCells.get(corruptionCellIndex);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Alter the cell

        // Validate the corrupted matrix
        assertFalse(Main.validate(matrix));

        // Attempt to detect the payload from the corrupted matrix
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}