import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test just ensures that Main.main() runs without throwing any exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEncodeDetectRoundtrip() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(payload, detectedPayload);

        // ASCII Rendering Stability
        String asciiRendering = Main.renderAscii(matrix);
        Assertions.assertNotNull(asciiRendering);
        Assertions.assertEquals(21, asciiRendering.split("\n").length); // 21 lines for a 21x21 matrix
        Assertions.assertTrue(asciiRendering.contains("#")); // Contains black cells
        Assertions.assertTrue(asciiRendering.contains(".")); // Contains white cells
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Intentionally flipping a data bit to introduce corruption.
        int dataSize = Main.ModuleMatrix.dataCellsOrder(21).size();
        int[] corruptCell = Main.ModuleMatrix.dataCellsOrder(21).get(dataSize / 2);
        matrix[corruptCell[0]][corruptCell[1]] = !matrix[corruptCell[0]][corruptCell[1]];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String payload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        Assertions.assertTrue(Main.validate(matrix));

        // Intentionally flipping a finder pattern cell to introduce corruption.
        int row = 0, col = 0; // Top left Finder Pattern
        int offset = 3; // Changing a cell inside the finder pattern template
        matrix[row + offset][col + offset] = !matrix[row + offset][col + offset];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}