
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
        assertNotNull(renderedMatrix, "Rendered ASCII representation is null");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip a single data bit to simulate corruption
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        if (!dataCells.isEmpty()) {
            int[] corruptedCell = dataCells.get(0);
            matrix[corruptedCell[0]][corruptedCell[1]] = !matrix[corruptedCell[0]][corruptedCell[1]];

            assertFalse(Main.validate(matrix), "Matrix validation should fail due to corruption");

            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertEquals("Invalid matrix", exception.getMessage(), "Incorrect exception message for corrupted matrix");
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a single cell in a finder pattern to simulate corruption
        FinderPattern fp = new FinderPattern();
        List<int[]> quietZone = fp.quietZoneCells(0, 0);
        if (!quietZone.isEmpty()) {
            int[] corruptedCell = quietZone.get(0);
            matrix[corruptedCell[0]][corruptedCell[1]] = !matrix[corruptedCell[0]][corruptedCell[1]];

            assertFalse(Main.validate(matrix), "Matrix validation should fail due to finder pattern corruption");

            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.detectPayload(matrix);
            });
            assertEquals("Invalid matrix", exception.getMessage(), "Incorrect exception message for corrupted matrix");
        }
    }
}