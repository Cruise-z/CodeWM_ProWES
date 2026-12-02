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
        String asciiRendering = Main.renderAscii(matrix);
        boolean isValid = Main.validate(matrix);
        String detectedPayload = Main.detectPayload(matrix);

        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        assertTrue(isValid, "Matrix should be valid after encoding.");
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload.");
        assertFalse(asciiRendering.isEmpty(), "ASCII rendering should not be empty.");
    }

    @Test
    public void testDataCellCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a data cell
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(matrix.length);
        if (!dataCells.isEmpty()) {
            int[] corruptCell = dataCells.get(0);
            matrix[corruptCell[0]][corruptCell[1]] = !matrix[corruptCell[0]][corruptCell[1]];

            boolean isValid = Main.validate(matrix);
            Exception exception = null;
            try {
                Main.detectPayload(matrix);
            } catch (IllegalArgumentException e) {
                exception = e;
            }

            assertFalse(isValid, "Matrix should be invalid after data cell corruption.");
            assertNotNull(exception, "Detect payload should throw IllegalArgumentException after data cell corruption.");
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Corrupt a finder pattern
        FinderPattern fp = new FinderPattern();
        int[] corruptCell = fp.quietZoneCells(0, 0).get(0);
        matrix[corruptCell[0]][corruptCell[1]] = !matrix[corruptCell[0]][corruptCell[1]];

        boolean isValid = Main.validate(matrix);
        Exception exception = null;
        try {
            Main.detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            exception = e;
        }

        assertFalse(isValid, "Matrix should be invalid after finder pattern corruption.");
        assertNotNull(exception, "Detect payload should throw IllegalArgumentException after finder pattern corruption.");
    }
}