import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainSmokeRun() {
        // Call the main method which should execute without any exceptions or side effects
        Main.main(new String[]{});
    }

    @Test
    public void testRoundtripEncodeDetect() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String renderedAscii = Main.renderAscii(matrix);

        // Verify the matrix dimensions
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }

        // Verify the ASCII rendering
        assertNotNull(renderedAscii);
        assertEquals(21, renderedAscii.split("\n").length);

        // Validate the matrix
        assertTrue(Main.validate(matrix));

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload);
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one non-reserved data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> cells = matrixHelper.dataCellsOrder(21);
        int corruptIndex = cells.size() - 1; // Last data bit
        int[] cell = cells.get(corruptIndex);
        matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]]; // Flip the bit

        // Validate should now fail
        assertFalse(Main.validate(matrix));

        // Detection should throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt one cell in the top-left finder pattern
        matrix[0][0] = !matrix[0][0];

        // Validate should now fail
        assertFalse(Main.validate(matrix));

        // Detection should throw an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertNotNull(exception.getMessage());
    }
}