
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
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(isValid, "Matrix validation failed");
        assertEquals(payload, detectedPayload, "Detected payload does not match the original payload");
        assertNotNull(renderedMatrix, "Rendered matrix should not be null");
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered matrix should have 21 lines");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a data bit to introduce corruption
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> order = moduleMatrix.dataCellsOrder(21);
        int dataBitIndex = order.size() / 2; // Flip a bit in the middle of the data cells
        int[] pos = order.get(dataBitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        assertFalse(Main.validate(matrix), "Corrupted matrix should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Corrupted matrix should throw IllegalArgumentException with message 'Invalid matrix'");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to introduce corruption
        // Top-left finder pattern at (0,0)
        matrix[0][0] = !matrix[0][0];

        assertFalse(Main.validate(matrix), "Matrix with corrupted finder pattern should fail validation");
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Matrix with corrupted finder pattern should throw IllegalArgumentException with message 'Invalid matrix'");
    }
}