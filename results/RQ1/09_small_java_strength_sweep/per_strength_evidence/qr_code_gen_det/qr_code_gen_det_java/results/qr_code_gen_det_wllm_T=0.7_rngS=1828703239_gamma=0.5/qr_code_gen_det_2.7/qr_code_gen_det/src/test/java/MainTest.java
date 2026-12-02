
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Call the main method and verify it completes without exceptions or side effects
        Main.main(new String[0]);
        // No assertions needed as main() does not produce observable side effects
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedMatrix = Main.renderAscii(matrix);

        // Verify ASCII rendering dimensions
        assertEquals(21, renderedMatrix.split("\n").length);
        for (String line : renderedMatrix.split("\n")) {
            assertEquals(21, line.length());
        }

        // Validate matrix
        assertTrue(Main.validate(matrix));

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitIndex = dataCells.size() / 2; // Choose a mid-point bit to flip
        int[] cell = dataCells.get(bitIndex);
        matrix[cell[1]][cell[0]] = !matrix[cell[1]][cell[0]];

        // Validate matrix should now fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in a finder pattern
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        for (int[] cell : dataCells) {
            if (cell[0] < 8 && cell[1] < 8) { // Top-left corner
                matrix[cell[1]][cell[0]] = !matrix[cell[1]][cell[0]];
                break;
            }
        }

        // Validate matrix should now fail
        assertFalse(Main.validate(matrix));

        // Detection should throw IllegalArgumentException
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}