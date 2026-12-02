import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main to ensure it runs without exceptions.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        String asciiRendering = Main.renderAscii(matrix);

        Assertions.assertTrue(asciiRendering.length() == 21 * 22); // 21 rows, each followed by a newline
        Assertions.assertTrue(Main.validate(matrix));

        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupting a single data bit
        int[] dataCell = ModuleMatrix.dataCellsOrder(matrix.length).get(10); // Choosing 11th data cell
        matrix[dataCell[0]][dataCell[1]] = !matrix[dataCell[0]][dataCell[1]];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Intentionally corrupting a single bit in the top-left finder pattern
        matrix[1][1] = !matrix[1][1];

        Assertions.assertFalse(Main.validate(matrix));
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}