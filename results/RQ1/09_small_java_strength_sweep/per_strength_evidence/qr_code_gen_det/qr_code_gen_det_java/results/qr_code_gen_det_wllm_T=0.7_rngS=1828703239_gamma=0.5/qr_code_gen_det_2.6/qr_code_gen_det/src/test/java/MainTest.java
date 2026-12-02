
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

        // Verify ASCII rendering size and characters
        assertEquals(21, renderedMatrix.split("\n").length, "Rendered matrix should have 21 lines");
        for (String line : renderedMatrix.split("\n")) {
            assertEquals(21, line.length(), "Each line should have 21 characters");
            for (char c : line.toCharArray()) {
                assertTrue(c == '#' || c == '.', "Each character should be either '#' or '.'");
            }
        }

        // Validate matrix
        assertTrue(Main.validate(matrix), "Matrix validation should pass");

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        assertEquals(payload, detectedPayload, "Detected payload should match the original payload");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Flip one non-reserved data bit
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (!order.isEmpty()) {
            int[] cell = order.get(0);
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

            // Validate matrix
            assertFalse(Main.validate(matrix), "Matrix validation should fail after data bit corruption");

            // Attempt to detect payload
            Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
            assertEquals("Invalid matrix", exception.getMessage(), "Detect payload should throw IllegalArgumentException for corrupted matrix");
        }
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);

        // Alter a finder pattern cell
        FinderPattern pattern = new FinderPattern();
        List<int[]> quietZoneCells = pattern.quietZoneCells(0, 0);
        if (!quietZoneCells.isEmpty()) {
            int[] cell = quietZoneCells.get(0);
            matrix[cell[0]][cell[1]] = !matrix[cell[0]][cell[1]];

            // Validate matrix
            assertFalse(Main.validate(matrix), "Matrix validation should fail after finder pattern corruption");

            // Attempt to detect payload
            Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
            assertEquals("Invalid matrix", exception.getMessage(), "Detect payload should throw IllegalArgumentException for corrupted matrix");
        }
    }
}