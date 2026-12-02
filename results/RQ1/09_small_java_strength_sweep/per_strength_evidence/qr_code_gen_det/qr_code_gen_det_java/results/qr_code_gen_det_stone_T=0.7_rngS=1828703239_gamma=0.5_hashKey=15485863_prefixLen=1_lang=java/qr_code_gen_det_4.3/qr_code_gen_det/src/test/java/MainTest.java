import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String input = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(input);
        String renderedAscii = Main.renderAscii(matrix);

        Assertions.assertTrue(renderedAscii.matches("(#|\\.|\n){483}"), "Rendered ASCII should be 21x21 characters.");
        
        boolean isValid = Main.validate(matrix);
        Assertions.assertTrue(isValid, "Validation should succeed.");

        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(input, detectedPayload, "Detected payload should match the original.");
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String input = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(input);

        // Intentionally corrupt one data bit
        int[] firstDataPosition = ModuleMatrix.dataCellsOrder(ModuleMatrix.newMatrix(ModuleMatrix.SIZE)).get(0);
        matrix[firstDataPosition[0]][firstDataPosition[1]] = !matrix[firstDataPosition[0]][firstDataPosition[1]];

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid, "Validation should fail with corrupted data.");

        Exception thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        Assertions.assertNotNull(thrown.getMessage());
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String input = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(input);

        // Intentionally corrupt one cell of the top-left finder pattern
        int row = 0;
        int col = 0;
        int offset = (ModuleMatrix.FINDER_PATTERN_SIZE - 1) / 2;  // Middle of the finder pattern
        int middleRow = row + offset;
        int middleCol = col + offset;
        matrix[middleRow][middleCol] = !matrix[middleRow][middleCol];

        boolean isValid = Main.validate(matrix);
        Assertions.assertFalse(isValid, "Validation should fail with corrupted finder pattern.");

        Exception thrown = Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
        Assertions.assertNotNull(thrown.getMessage());
    }
}