import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void testMainSmoke() {
        // This test simply calls Main.main to ensure it runs without exceptions or side effects.
        Assertions.assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    public void testRoundtripEncodingDecoding() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Validate the matrix
        Assertions.assertTrue(Main.validate(matrix));

        // Render to ASCII for stability
        String rendered = Main.renderAscii(matrix);
        Assertions.assertNotNull(rendered);
        Assertions.assertEquals(21, rendered.split("\n").length);

        // Detect payload
        String detectedPayload = Main.detectPayload(matrix);
        Assertions.assertEquals(originalPayload, detectedPayload);
    }

    @Test
    public void testDataBitCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption by flipping a single data bit
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                if (!ModuleMatrix.isReserved(row, col)) {
                    matrix[row][col] = !matrix[row][col];
                    break;
                }
            }
        }

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempt to detect payload, expecting IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testFinderPatternCorruptionRejection() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in one of the finder patterns
        matrix[1][1] = !matrix[1][1]; // Altering the center cell of the top-left finder pattern

        // Validate the matrix, expecting it to be false
        Assertions.assertFalse(Main.validate(matrix));

        // Attempt to detect payload, expecting IllegalArgumentException
        Assertions.assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}