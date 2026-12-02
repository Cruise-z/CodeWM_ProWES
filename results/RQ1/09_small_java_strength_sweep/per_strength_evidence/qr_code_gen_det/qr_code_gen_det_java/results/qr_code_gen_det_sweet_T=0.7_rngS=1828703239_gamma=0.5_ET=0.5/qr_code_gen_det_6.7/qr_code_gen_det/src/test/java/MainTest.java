
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify its side-effect-free execution
        Main.main(new String[]{});   // No assertions needed as the method should run without exceptions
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

        assertTrue(renderedMatrix.chars().anyMatch(ch -> ch == '#' || ch == '.') && renderedMatrix.chars().filter(ch -> ch == '\n').count() == 21);
    }

    @Test
    public void testValidate() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        assertTrue(Main.validate(matrix));

        // corrupt the matrix to invalidate it
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix));
    }

    @Test
    public void testDetectPayload() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(payload, detectedPayload);

        // corrupt the matrix to invalidate it
        matrix[0][0] = !matrix[0][0];

        // expecting an exception when the matrix is corrupted
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testDataOverflow() {
        // Generate a payload larger than can fit in the matrix
        StringBuilder largePayloadBuilder = new StringBuilder();
        for (int i = 0; i < 256; i++) {
            largePayloadBuilder.append('A');
        }
        String largePayload = largePayloadBuilder.toString();

        // Ensure the method throws an IllegalArgumentException for overflow
        assertThrows(IllegalArgumentException.class, () -> Main.encodeToMatrix(largePayload));
    }

    @Test
    public void testMatrixDataCellCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // corrupt a single data cell
        for (int[] pos : new ModuleMatrix().dataCellsOrder(21)) {
            matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];
            break;    // corrupt just one data cell
        }

        // validate and detection should now fail because of the corruption
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruption() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // corrupt a single cell in a finder pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (matrix[r][c]) {
                    matrix[r][c] = !matrix[r][c];
                    break;    // corrupt just one cell
                }
            }
        }

        // validate and detection should now fail because of the corruption
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}