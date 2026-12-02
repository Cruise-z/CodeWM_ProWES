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
        int bitIndex = order.size() - 1; // Flip the last data bit
        int[] pos = order.get(bitIndex);
        matrix[pos[0]][pos[1]] = !matrix[pos[0]][pos[1]];

        assertFalse(Main.validate(matrix), "Matrix validation should fail due to corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Expected exception message for invalid matrix");
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell to introduce corruption
        matrix[2][2] = !matrix[2][2]; // Alter a cell in the top-left finder pattern

        assertFalse(Main.validate(matrix), "Matrix validation should fail due to finder pattern corruption");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage(), "Expected exception message for invalid matrix");
    }
}